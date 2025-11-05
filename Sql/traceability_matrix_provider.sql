create table if not exists traceability_matrix_provider(
provider_id bigint not null,
provider_code varchar(255) null,
name varchar(255) null,
trace_available char null,
pii_data_available char null,
access_sheet varchar(255) null,
trace_id varchar(255) null,
fire_wall_mainfest varchar(255) null,
cloud_front varchar(255) null,
speedy_route varchar(255) null,
is_available char null,
constraint traceability_matrix_provider_pk primary key(provider_id));