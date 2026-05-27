resource "aws_instance" "ubuntu_vm" {
  ami                    = "ami-0fe18bc3cfa53a248"
  instance_type          = "t3.micro"

  subnet_id              = "subnet-045dd100f926b30d7"
  vpc_security_group_ids = ["sg-0a580e93e8cc51268"]

  associate_public_ip_address = true

  key_name = "chave-de-acesso-class-2"

  tags = {
    Name = "ubuntu-terraform"
  }
}

output "public_ip" {
  value = aws_instance.ubuntu_vm.public_ip
}