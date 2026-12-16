# ХИМИК — Лаборатория будущего

Android-приложение для изучения периодической системы и безопасного моделирования химии.

## Состояние проекта

Ранняя техническая версия 0.1.0:
- каталог 118 элементов с атомным номером, символом, ориентировочным массовым числом и семейством;
- просмотр протонов, электронов нейтрального атома и оценочного числа нейтронов выбранного нуклида;
- простая лабораторная форма для выбора двух элементов;
- локальный журнал качественного анализа;
- GitHub Actions workflow для сборки debug APK.

## Научные ограничения

Число нейтронов в карточке — ориентир для указанного массового числа, а не полный список изотопов. Реальные элементы имеют набор изотопов, а у некоторых нет стабильных изотопов. Электроны и протоны нейтрального атома указаны по атомному номеру.

Текущая лаборатория не вычисляет достоверные продукты реакций, энергии связи, вероятности ядерных реакций или сечения синтеза. Она не подтверждает открытие новых элементов. Для таких возможностей нужны проверенные научные наборы данных и специализированные физические модели. Любые гипотетические результаты будут маркироваться отдельно от экспериментально подтверждённых фактов.

## Сборка

GitHub Actions автоматически собирает app-debug.apk при push в main или вручную через Actions → Android build → Run workflow.

## Следующие этапы

1. Расширить данные до изотопов, электронных конфигураций, степеней окисления и физических свойств с указанием источников.
2. Добавить уравнивание химических реакций и проверку сохранения атомов и заряда.
3. Реализовать 3D-визуализацию атомных моделей и молекулярной геометрии.
4. Добавить отдельный учебный симулятор ядерных процессов с явными ограничениями модели.
5. Сохранять эксперименты локально между запусками.
6. Подключать ИИ-ассистента только как аналитический слой с проверкой ответов по научной базе, а не как источник неподтверждённых «открытий».


## Added in development

- Interactive atom constructor: change proton, neutron and electron counts; calculate atomic number, mass number and ion charge; save the particle model to the local research journal.
- Electron configuration and shell distribution helper (educational Aufbau-order approximation; known exceptions and detailed orbital physics still require a verified dataset).
- Formula parser with nested parentheses, such as Ca(OH)2 and Al2(SO4)3.
- Equation-side parser with coefficients and atom conservation checks; interactive screen for comparing both sides.
- Research journal persists locally using Android SharedPreferences.

## Build policy

Automatic push-triggered builds are intentionally disabled during development. The Android workflow is manual-only and must not be run until the user-approved feature-complete milestone.
