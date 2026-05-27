resource "aws_dynamodb_table" "tabela" {

  name         = "aws-classe-tabela"
  billing_mode = "PAY_PER_REQUEST"

  hash_key = "chave"

  attribute {
    name = "chave"
    type = "S"
  }

  tags = {
    Name = "aws-classe-tabela"
  }
}