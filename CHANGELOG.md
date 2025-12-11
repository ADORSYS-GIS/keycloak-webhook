# Changelog

## [next]

### Fixed

- Eliminated all split package warnings for Keycloak Java Platform Module System (JPMS) compliance
  - Refactored models to provider-specific packages (http.models, amqp.models, syslog.models)
  - Refactored Handler and Factory classes to provider-specific packages (http, amqp, syslog)
  - Updated SPI service loader files with new fully-qualified class names

## [0.8.3] - 2025-03-04

### Added

- Support for Keycloak 21 -> 26
- Split the project into multiple modules
- Added dependabot for automatic updates of dependencies

[next]: https://github.com/vymalo/keycloak-webhook/compare/v0.8.3...HEAD
[0.8.3]: https://github.com/vymalo/keycloak-webhook/commits/v0.8.3
