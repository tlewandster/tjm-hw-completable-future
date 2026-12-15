Pomiar sekwencyjny - 406 ms — dwa zapytania sekwencyjnie w jednym wątku.
Pomiar asynchroniczny - 202 ms — dwa zapytania asynchroniczne w dwóch osobnych wątkach jednocześnie.
Różnica wynika z tego, że w pierwszym przypadku okresy oczekiwania na odpowiedź sumowały się,
a w drugim okresy rozpoczynały się i kończyły w tym samym momencie.

