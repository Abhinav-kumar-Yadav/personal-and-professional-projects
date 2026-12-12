# Python Currency Converter

A beginner-friendly Python project for currency conversion, built with a longer-term goal of growing into a Textual terminal application that can host several small utilities. The currency converter is the first component. Future ideas include a PDF converter and a weather tool.

> **Project status:** The app is currently a command-line currency-conversion prototype. The Textual application shell, login screen, home menu, theme selection, and converter screen are planned, but are not implemented yet. This README describes what exists today and tracks the agreed next steps.

## Current progress

- **Currency converter:** `components/currency_converter.py` asks for source and target currency codes and an amount, then calls the ExchangeRate-API pair endpoint and prints the result.
- **API configuration:** The prototype reads `API_KEY` from the process environment and calls `load_dotenv()` to support local dotenv configuration. Keep real keys private; never commit or print them.
- **Textual foundation:** Textual is listed in the project dependencies, and `src/python_currency_converter/style.tcss` is present. The current converter still uses terminal prompts and output.
- **Main entry point:** `src/python_currency_converter/main.py` is still a greeting stub. Login, navigation, and themes are not available yet.
- **Plans and specifications:** The implementation sequence and acceptance criteria are documented in the workspace `plans/` and `specs/` directories.

## Planned application experience

The planned app will be built incrementally, one small task at a time when requested:

1. Convert the currency converter into a reusable Textual screen with input validation, conversion results, and readable API/network error states.
2. Turn `main.py` into the Textual app shell. Start with an email/password UI gate that requires non-empty fields but does not verify identity, store credentials, or use a database.
3. Show a home menu after the gate. The currency converter will be available; future tools such as PDF Converter and Weather will appear as disabled “coming soon” items.
4. Support `--theme hacker`, `--theme normal`, `--theme danger`, and `--theme dark`, with complete palettes. `normal` will be the default, and unsupported values will report the valid choices and exit with an error.

The converter screen is planned first; main-app integration follows. Each requested implementation task should be completed and checked before pausing for the next instruction.

## Requirements

- Python 3.14 or newer, as specified in `pyproject.toml`.
- A working internet connection for live conversions.
- An ExchangeRate-API key provided as `API_KEY` in the process environment or local dotenv configuration.

The dependency declarations are still evolving. The current converter imports `requests` and `python-dotenv`; check the project dependency files if setting up a fresh environment, because they may need to be aligned before the app is packaged as a working install.

## Run the current converter prototype

From this project directory, with the required dependencies installed and `API_KEY` configured, run:

```bash
python components/currency_converter.py
```

The prototype prompts for the source code, target code, and amount in the terminal. The future Textual app will have a different launch flow once its entry point is implemented.

## API key and privacy

- Do not put a real API key in source code, README examples, screenshots, logs, or commits.
- Keep local secret configuration out of version control. Use a placeholder such as `API_KEY=your_key_here` only in private setup notes; replace it locally with your own key.
- The planned login screen is a UI gate only. It is not secure authentication and must not be used to protect sensitive data.

## Development roadmap

- [ ] Build the reusable Textual currency converter screen.
- [ ] Add form validation and responsive conversion/error handling.
- [ ] Add the Textual login gate and home menu in `main.py`.
- [ ] Add theme argument parsing and the four complete palettes.
- [ ] Align runtime dependencies and package entry-point behavior.
- [ ] Add future utilities when they are selected and implemented.

## Keeping this README current

When a feature is integrated into the project, update this README in the same change. Move completed roadmap items to the current-progress section, describe the new user-visible behavior, and update setup or run instructions if they changed. Keep planned features clearly marked as planned until they are implemented and verified.
