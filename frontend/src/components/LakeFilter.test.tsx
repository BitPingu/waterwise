import React from 'react';
// eslint-disable-next-line n/no-unpublished-import
import {render, fireEvent, screen, within} from '@testing-library/react';
import LakeSelect from './LakeFilter';

describe('LakeFilter Component', () => {
  const handleLakeChange = jest.fn();

  beforeEach(() => {
    jest.clearAllMocks();
  });

  test('renders filter', () => {
    render(
      <LakeSelect
        lakes={['Blue Chalk Lake', 'Chub Lake']}
        selectedLake={''}
        onLakeChange={handleLakeChange}
        dataTestId="select"
      />
    );

    // Check for filter
    expect(screen.getByTestId('select')).toBeInTheDocument();
  });

  test('updates filter on selected lake', () => {
    const {getByRole} = render(
      <LakeSelect
        lakes={['Blue Chalk Lake', 'Chub Lake']}
        selectedLake={'Blue Chalk Lake'}
        onLakeChange={handleLakeChange}
        dataTestId="select"
      />
    );

    // try select
    fireEvent.mouseDown(getByRole('combobox'));
    const listbox = within(getByRole('listbox'));
    fireEvent.click(listbox.getByText('Blue Chalk Lake'));

    // Assert the value of selected lake
    expect(getByRole('combobox')).toHaveTextContent('Blue Chalk Lake');
  });
});
