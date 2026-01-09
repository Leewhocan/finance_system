# finance_system - Система управления финансами

**Требования к проекту:**
- Java 21 или выше
- H2 Database


## Функциональность
### Основные возможности:
- **Регистрация и авторизация** пользователей
- **Добавление транзакций** (доходы/расходы) по категориям
- **Управление категориями** - создание, переименование
- **Установка бюджетов** по категориям расходов
- **Финансовые отчеты** - общие и по категориям
- **Контроль бюджета** - уведомления о превышении
- **Детальные отчеты по категориям** - просмотр всех транзакций в категории

### Типы операций:
- **Доходы** - положительные суммы
- **Расходы** - отрицательные суммы
- **Бюджеты** - лимиты расходов по категориям

### Анонимные действия (до входа в систему)

1. **Регистрация**
   ```
   =====================================
   Anonymous user
   Available actions:
        1. Register
        2. Login
        3. Exit

   Choose action: 1
   Enter your name: lee
   Enter your password: password
   ```

2. **Вход в систему**
   ```
   Choose action: 2
   Enter your name: lee
   Enter your password: password
   Hello lee!
   ```

### Действия авторизованного пользователя

1. **Добавление транзакции**
   ```
   =====================================
   Current user: lee. Balance: 0
   Available actions:
        1. Add transaction
        2. Set budget
        3. Change category name
        4. Show my report
        5. Show category report
        6. Logout
        7. Exit

   Choose action: 1
   Category to add transaction: Car
   Amount (positive for income, negative for expense): -600
   Successfully created expense for Car: 600
   ```

2. **Установка бюджета**
   ```
   Choose action: 2
   Category to set budget: Car
   Budget: 2000
   Successfully changed budget of Car to 2000
   ```

3. **Просмотр общего отчета**
   ```
   Choose action: 4
   Full income: 0
   Income by category:
        No data
   Full expense: 600
   Budget by category:
        Car: 2000. Remains: 1400
   ```

4. **Просмотр отчета по категории**
   ```
   Choose action: 5
   Category name: Car
   Income: 0
   Expense: -600. Budget: 2000. Remains: 1400
   All transactions:
        expense for Food: 600
   ```

5. **Переименование категории**
   ```
   Choose action: 3
   Category to change name: Car
   New name: Service
   Successfully changed name of Car to Service
   ```
