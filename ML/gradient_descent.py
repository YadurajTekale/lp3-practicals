import matplotlib.pyplot as plt

def f(x):
    return (x + 3) ** 2

def grad(x):                 # derivative of (x+3)^2
    return 2 * (x + 3)

x = 2                        # starting point
lr = 0.1                     # learning rate
precision = 0.000001
max_iters = 10000
xs = [x]

for i in range(max_iters):
    step = lr * grad(x)
    x = x - step             # move against the slope
    xs.append(x)
    if abs(step) < precision:
        break

print("Iterations:", i + 1)
print("Local minimum at x =", round(x, 4), " y =", round(f(x), 6))

plt.plot(xs, [f(v) for v in xs], marker="o")
plt.xlabel("x")
plt.ylabel("y = (x+3)^2")
plt.title("Gradient descent path")
plt.show()
