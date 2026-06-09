create table if not exists jugadores (
    id bigint auto_increment primary key,
    nombre varchar(255) not null unique
);

create table if not exists entrenamientos (
    id bigint auto_increment primary key,
    numero_entrenamiento int not null,
    fecha datetime
);

create table if not exists jugador_entrenamiento (
    id bigint auto_increment primary key,
    potencia_tiro double not null,
    velocidad double not null,
    pases int not null,
    resultado double,
    jugador_id bigint,
    entrenamiento_id bigint,
    foreign key (jugador_id) references jugadores(id),
    foreign key (entrenamiento_id) references entrenamientos(id)
);