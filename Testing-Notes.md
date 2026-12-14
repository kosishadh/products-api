
ProductServiceTest tests service operations using mocked repository responses, DigitalProductTest tests price validation and discount boundaries, and InMemoryProductRepositoryTest tests saving, searching and deleting products.

The repository is mocked in ProductServiceTest to isolate the service from the actual storage implementation, meaning failures help identify problems in service behaviour rather than the real repository implementation.

The coverage report showed [YOUR PRODUCT SERVICE COVERAGE]% line coverage for ProductService, while [YOUR UNTESTED CODE] remains untested.
