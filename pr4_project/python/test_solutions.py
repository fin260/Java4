import unittest
from solutions import sum_to, power, reverse_string, fib


class RecursionTests(unittest.TestCase):
    def test_sum(self):
        for n in range(101):
            self.assertEqual(sum_to(n), n * (n + 1) // 2)
        self.assertEqual(sum_to(-4), 0)

    def test_power(self):
        for b in (-3, 0, 2, 5):
            for e in range(12):
                self.assertEqual(power(b, e), b ** e)
        with self.assertRaises(ValueError):
            power(2, -1)

    def test_reverse(self):
        for text in ("", "a", "abc", "hello", "рекурсия", "🙂аб"):
            self.assertEqual(reverse_string(text), text[::-1])
        self.assertEqual(reverse_string("рекурсия"), "яисрукер")

    def test_fibonacci(self):
        fib.cache_clear()
        a, b = 0, 1
        for n in range(101):
            self.assertEqual(fib(n), a)
            a, b = b, a + b
        self.assertEqual(fib(60), 1548008755920)
        self.assertGreater(fib.cache_info().hits, 0)
        with self.assertRaises(ValueError):
            fib(-1)


if __name__ == "__main__":
    unittest.main()
