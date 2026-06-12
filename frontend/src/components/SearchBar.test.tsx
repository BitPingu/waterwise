import React from 'react';
// eslint-disable-next-line n/no-unpublished-import
import {render, fireEvent, screen} from '@testing-library/react';
import SearchBar from './SearchBar';

describe('SearchBar Component', () => {
  const onSearchChange = jest.fn();
  const onClearSearch = jest.fn();

  beforeEach(() => {
    jest.clearAllMocks();
  });

  test('renders SearchBar with placeholder', () => {
    render(
      <SearchBar
        searchTerm=""
        onSearchChange={onSearchChange}
        onClearSearch={onClearSearch}
        placeholder="Search by Lake"
      />
    );

    // Check for placeholder text
    expect(screen.getByPlaceholderText('Search by Lake')).toBeInTheDocument();
  });

  test('updates search term on typing', () => {
    render(
      <SearchBar
        searchTerm="Blue Lake"
        onSearchChange={onSearchChange}
        onClearSearch={onClearSearch}
        placeholder="Search by Lake"
      />
    );

    const input = screen.getByPlaceholderText(
      'Search by Lake'
    ) as HTMLInputElement; // Cast to HTMLInputElement
    fireEvent.change(input, {target: {value: 'Blue Lake'}});

    // Assert the value of the input after typing
    expect(input.value).toBe('Blue Lake');
  });

  test('clears search term on clear button click', () => {
    render(
      <SearchBar
        searchTerm="Blue Lake"
        onSearchChange={onSearchChange}
        onClearSearch={onClearSearch}
        placeholder="Search by Lake"
      />
    );

    const clearButton = screen.getByTestId('clear-button');
    fireEvent.click(clearButton);

    // Verify that onClearSearch was called
    expect(onClearSearch).toHaveBeenCalled();
  });
});
