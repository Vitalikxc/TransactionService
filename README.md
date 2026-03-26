# Money Transfer System

A program for automated processing of money transfer files and maintaining account and transaction records.

## Features

The program provides two main operation modes:

1. **Transfer File Parsing** - processing all `.txt` files from the `input` directory, executing transfers between 
accounts, and archiving processed files to the `archive` directory.
2. **Report Viewing** - displaying a list of all executed transfers from the report file (`output/history.txt`).

## Project Structure
money-transfers/
<br>│
<br>├── src/
<br>│ └── main/
<br>│ └── java/
<br>│ └── org/
<br>│ └── example/
<br>│ ├── Main.java # Application entry point
<br>│ │
<br>│ ├── model/ # Data models layer
<br>│ │ ├── Account.java # Account entity class
<br>│ │ └── Transaction.java # Transaction entity class
<br>│ │
<br>│ ├── service/ # Service layer
<br>│ │ └── processor/ # Processors
<br>│ │ ├── FileProcessor.java # File processing handler
<br>│ │ └── TransactionProcessor.java # Transaction processing handler
<br>│ │
<br>│ ├── validator/ # Validation layer
<br>│ │ ├── AccountValidator.java # Account validator
<br>│ │ ├── InputTransactionValidator.java # Input data validator
<br>│ │ └── TransactionValidator.java # Transaction validator
<br>│ │
<br>│ ├── exception/ # Exception layer
<br>│ │ ├── FileProcessingException.java # File processing error
<br>│ │ ├── FilesNotFoundException.java # Files not found
<br>│ │ ├── InvalidAccountException.java # Invalid account
<br>│ │ ├── InvalidTransactionException.java # Invalid transaction
<br>│ │ ├── InvalidTransactionSumException.java # Invalid amount
<br>│ │ └── OperationNotFoundException.java # Operation not found
<br>│ │
<br>│ └── util/ # Utilities
<br>│ └── Constants.java # Application constants
<br>│
<br>├── resources/ # Resources directory
<br>│ └── accounts/
<br>│ └── accounts.txt # Account numbers and balances file
<br>│
<br>├── input/ # Input files directory (create manually)
<br>│
<br>├── archive/ # Archived files directory
<br>│
<br>├── output/ # Output files directory
<br>│ └── history.txt # Transaction history report file
<br>│
<br>└── test/ # Test files directory

## Diagram
![img_1.png](img_1.png)