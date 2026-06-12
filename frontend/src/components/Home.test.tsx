// eslint-disable-next-line n/no-unpublished-import
import {act, render} from '@testing-library/react';
import * as drinkingWaterData from '../internals/data/drinkingWater';
import Home from './Home';
import React from 'react';

const mockedDrinkingWaterData: drinkingWaterData.WaterSample[] = [
  {
    id: '1',
    lake: 'Blue Chalk Lake',
    stationCode: 'BC',
    station: '03007754001',
    sampleDate: '2016-05-02T00:00:00.000+00:00',
    granAlkalinity: 5.61,
    ca: 2.06,
    cl: 0.27,
    specificConductance: 22.1,
    dic: 1.94,
    doc: 1.8,
    fe: 50,
    potassium: 0.31,
    mg: 0.56,
    na: 0.68,
    nh4Nh3: 4,
    no3No2: 42,
    tkn: 163,
    tn: 205,
    ph: 6.39,
    tp: 5.1,
    sio3: 0.66,
    so4: 3.3,
    hardness: 0,
  },
];

jest.mock('../internals/data/drinkingWater');

describe('home', () => {
  it('has 4 cards', async () => {
    // Mock the resize observer
    global.ResizeObserver = class {
      observe = () => {};
      unobserve = () => {};
      disconnect = () => {};
    };

    // Mock data fetching functions
    jest
      .spyOn(drinkingWaterData, 'getDrinkingWaterData')
      .mockResolvedValue(mockedDrinkingWaterData);
    jest.spyOn(drinkingWaterData, 'getLakeNames').mockResolvedValue([]);
    jest
      .spyOn(drinkingWaterData, 'getHistoricalPhDataOfLake')
      .mockResolvedValue([]);
    jest
      .spyOn(drinkingWaterData, 'getPollutantDataOfLake')
      .mockResolvedValue([]);
    jest
      .spyOn(drinkingWaterData, 'getPollutantDataOfAllLakes')
      .mockResolvedValue([]);

    await act(async () => {
      render(<Home />);
    });

    const cards = document.querySelectorAll(
      '.MuiCard-root p.MuiTypography-root'
    );
    expect(cards.length).toEqual(2);
  });
});
