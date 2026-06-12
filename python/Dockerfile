# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY requirements.txt .

# Install requests and cron
RUN pip install -r requirements.txt && apt-get update && apt-get -y install cron && apt-get clean

EXPOSE 8008

# Define environment variable for FastAPI
ENV HOST 0.0.0.0
ENV PORT 8008

COPY . .

# These next lines set up a cron job to
# run the script every 24 hours.
# not necessary for testing but useful
# for deployment.

COPY waterwise-cron /etc/cron.d/waterwise-cron

# Give execution rights on the cron job, Apply cron job,
# and Create a log file to store the output from the cron job
RUN chmod 0644 /etc/cron.d/waterwise-cron && crontab /etc/cron.d/waterwise-cron && touch /var/log/cron.log


# Run the command on container startup
CMD ["sh","-c","uvicorn fetcher:app --host 0.0.0.0 --port 8008; cron && tail -f /var/log/cron.log;"]
