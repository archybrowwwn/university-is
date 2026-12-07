# Университетская информационная система (UML, лабораторная 10)

Модель и реализация на Java: университет, факультеты, кафедры, сотрудники
(административные и научные), преподаватели, курсы, проекты.

## Структура репозитория
- `src/university/` — исходный код Java
- `model/university.vpp` — модель Visual Paradigm (диаграмма классов)
- `diagrams/` — диаграммы в PNG; исходники use case, sequence и activity в `diagrams.drawio`
- `screenshots/run.png` — компиляция и запуск

## Сборка и запуск
```
chcp 65001
javac -encoding UTF-8 -d out src\university\*.java
java -Dfile.encoding=UTF-8 -cp out Main
```

## Диаграмма классов
Сначала построена реинжинирингом из кода (Visual Paradigm, Instant Reverse):

![class reverse](diagrams/class_reverse.png)

Затем уточнена: композиция University–Faculty и Faculty–Institute, агрегация
Institute–ResearchAssociate, кратности, убраны дублирующие линии:

![class final](diagrams/class_final.png)

Примечание: на диаграмме показаны основные направления навигации связей.
В коде ссылки в `teach`, `attachToInstitute` и `joinProject` поддерживаются
с обеих сторон.

## Диаграмма прецедентов
Единая система «Университетская информационная система».

![usecase](diagrams/usecase.png)

| Прецедент | Код |
|---|---|
| Добавить факультет | `University.addFaculty` |
| Добавить кафедру на факультет | `Faculty.addInstitute` |
| Зарегистрировать сотрудника | конструкторы `Employee` и наследников |
| Прикрепить сотрудника к кафедре | `ResearchAssociate.attachToInstitute` |
| Включить сотрудника в проект | `ResearchAssociate.joinProject` |
| Назначить курс преподавателю | `Lecturer.teach` |
| Просмотреть число сотрудников | `Employee.counter` |

## Диаграмма последовательностей
Прецедент «Включить сотрудника в проект»:

![sequence](diagrams/sequence.png)

## Диаграмма активностей
Прецедент «Назначить курс преподавателю»:

![activity](diagrams/activity.png)

## Результат выполнения
![run](screenshots/run.png)

## Примечание
Use case, sequence и activity нарисованы в draw.io, исходник `diagrams/diagrams.drawio`.