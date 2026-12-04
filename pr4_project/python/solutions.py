"""Четыре решения из recursion_workshop.html, Python 3."""
from functools import lru_cache


def sum_to(n):
    if n <= 0:
        return 0
    return n + sum_to(n - 1)


def power(base, exp):
    if exp < 0:
        raise ValueError("exp должен быть неотрицательным")
    if exp == 0:
        return 1
    return base * power(base, exp - 1)


def reverse_string(s):
    if len(s) <= 1:
        return s
    return reverse_string(s[1:]) + s[0]


@lru_cache(maxsize=None)
def fib(n):
    if n < 0:
        raise ValueError("n должен быть неотрицательным")
    if n <= 1:
        return n
    return fib(n - 1) + fib(n - 2)


if __name__ == "__main__":
    print("sum_to(5) =", sum_to(5))
    print("power(2, 10) =", power(2, 10))
    print('reverse_string("рекурсия") =', reverse_string("рекурсия"))
    print("fib(60) =", fib(60))
