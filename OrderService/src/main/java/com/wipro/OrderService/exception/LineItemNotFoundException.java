package com.wipro.OrderService.exception;

public class LineItemNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public LineItemNotFoundException() {
        super();
    }

    public LineItemNotFoundException(String message) {
        super(message);
    }
}
