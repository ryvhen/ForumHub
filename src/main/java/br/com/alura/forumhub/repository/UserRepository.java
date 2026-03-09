package br.com.alura.forumhub.repository;

import br.com.alura.forumhub.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
