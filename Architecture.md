
# Architecture Notes

## Layer Audit

A — Pass. ProductController depends on ProductService and does not directly access ProductRepository.

B — To verify. ProductService should not use HTTP classes such as ResponseEntity or HttpStatus.

C — Pass. ProductController delegates operations to ProductService without containing business rules.

D — To verify. Errors should be thrown in the service and converted into HTTP status codes by GlobalExceptionHandler.

E — To verify. ProductService should depend on the ProductRepository interface rather than its implementation.

F — Pass. Constructor injection is used in ProductController.

G — To verify. Spring service and controller classes should not contain per-request data in instance fields.

