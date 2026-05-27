resource "aws_db_subnet_group" "mysql_subnets" {

  name = "mysql-subnet-group"

  subnet_ids = [
    "subnet-0b2aa1ecaf1154acf",
    "subnet-07996ce115b42157d",
    "subnet-04539d69f46f30f91"
  ]

  tags = {
    Name = "mysql-subnet-group"
  }
}

resource "aws_db_instance" "mysql" {

  identifier = "mysql-lab"

  engine         = "mysql"
  engine_version = "8.0"

  instance_class = "db.t4g.micro"

  allocated_storage = 20
  storage_type      = "gp3"

  db_name  = "meu_banco"
  username = "admin"
  password = "D12d14l6m39"

  publicly_accessible = true

  vpc_security_group_ids = [
     "sg-02b98dcae14bb06a9"
  ]

  db_subnet_group_name = aws_db_subnet_group.mysql_subnets.name

  skip_final_snapshot = true

  deletion_protection = false

  multi_az = false

  backup_retention_period = 0

  tags = {
    Name = "mysql-lab"
  }
}



output "rds_endpoint" {
  value = aws_db_instance.mysql.endpoint
}