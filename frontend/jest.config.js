/** @type {import('ts-jest').JestConfigWithTsJest} **/

module.exports = {
  testEnvironment: 'jsdom',
  collectCoverageFrom: ['src/components/*.ts*'],
  transform: {
    '^.+.tsx?$': ['ts-jest', {}],
  },
  moduleNameMapper: {
    '\\.(css|less|scss|sass)$': 'identity-obj-proxy',
    '^@splinetool/react-spline$':
      '<rootDir>/__mocks__/@splinetool/react-spline.js',
  },
  setupFilesAfterEnv: ['<rootDir>/src/setupTests.ts'],
};
