// eslint-disable-next-line n/no-unpublished-import
import {render, screen} from '@testing-library/react';
import React from 'react';
import NumberCard from './NumberCard';

describe('numberCard', () => {
  it('renders with placeholder content', async () => {
    render(
      <NumberCard title={'Placeholder Title'} value={'Placeholder Value'} />
    );
    const title = screen.getByText('Placeholder Title');
    const value = screen.getByText('Placeholder Value');
    expect(title).toBeInTheDocument();
    expect(title).toBeInstanceOf(HTMLHeadingElement);
    expect(value).toBeInTheDocument();
    expect(value).toBeInstanceOf(HTMLParagraphElement);
  });
});
