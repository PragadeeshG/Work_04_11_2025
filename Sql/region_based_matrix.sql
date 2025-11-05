create table if not exists region_based_matrix(
provider_id bigint not null,
provider_code varchar(255) null,
name varchar(255)  null,
region_name varchar(255) null,
org_unit varchar(255) null,
domain varchar(255) null,
sub_domain varchar(255) null,
box_name varchar(255) null,
doc_hold_status varchar(255) null,
constraint region_based_matrix_pk primary key(provider_id));