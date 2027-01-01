create table wishlist(
    product_id tinyint not null,
    user_id  bigint not null,
    constraint pk_wishlist primary key (product_id, user_id)
);

alter table wishlist
     add constraint fk_wishlist_on_product foreign key (product_id) references products(id);

alter table wishlist
    add constraint fk_wishlist_on_user foreign key (user_id) references users(id);

alter table users
    modify email varchar(255) not null;

alter table users
    modify name varchar(255) not null;

alter table users
    modify password varchar(255) not null;