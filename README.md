# LP-III practicals

| Folder | Programs | Language |
|---|---|---|
| `DAA/` | Fibonacci, Huffman, Fractional Knapsack, 8 Queens | Java |
| `ML/` | Uber fare (LR vs RF), KNN diabetes, K-Means elbow, Gradient descent | Python |
| `BT/` | StudentData smart contract (struct, array, fallback) | Solidity |
| `notes/` | One .txt per practical (all 12): aim, memory hook or steps, code, output, mistakes and viva Q&A | Text |

## Run on Ubuntu

### DAA (Java)
```bash
cd DAA
javac Fibonacci.java && java Fibonacci
javac Huffman.java && java Huffman
javac FractionalKnapsack.java && java FractionalKnapsack
javac EightQueens.java && java EightQueens
```
No Java? `sudo apt install default-jdk`

### ML (Python)
Put the dataset CSV in the `ML/` folder first (`uber.csv`, `diabetes.csv`, `sales_data_sample.csv`).
```bash
cd ML
python3 gradient_descent.py     # needs no CSV, good first test
python3 uber.py
python3 knn.py
python3 kmeans.py
```
Missing libraries? `sudo apt install python3-pandas python3-sklearn python3-matplotlib python3-seaborn`

Close each graph window to let the program continue.

### BT (Solidity)
Open https://remix.ethereum.org, create `StudentData.sol`, paste the code, compile with 0.8.x and deploy on Remix VM. Gas and transaction cost show in the Remix console.
