alter table products
    drop foreign key products_categories_id_fk,
    add constraint products_categories_restrict_fk
         foreign key (category_id) references categories (id)
         on delete restrict;