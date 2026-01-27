Необходимые инструменты для запуска приложения:
1.IDEA Community
1.1. Должен быть установлен плагин Database Navigator
2. Установить pgAdmin
3. Развернуть PostgrSQL в Docker
3.1. Загрузить официальный образ PostgrSQL
3.2. Запустить контейнер с нужными параметрами
3.3. Настроить доступ к базе (localhost, порт 5432, указать логин и пароль)
3.4. Создать в БД две таблицы account с колонками id, name, value и spend с колонками id, account_id(FK), spend_category, spend
