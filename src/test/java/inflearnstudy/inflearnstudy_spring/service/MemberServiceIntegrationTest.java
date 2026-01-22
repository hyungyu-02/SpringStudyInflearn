package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Member;
import inflearnstudy.inflearnstudy_spring.repository.MemberRepository;
import inflearnstudy.inflearnstudy_spring.repository.MemoryMemberRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional // 테스트를 수행하는 트랜잭션을 수행 후 "롤백"을 자동으로 해줌
class MemberServiceIntegrationTest {

    @Autowired MemberService memberService;
    @Autowired MemberRepository memberRepository;

    @Test
    @DisplayName("MemberService 회원가입 테스트")
    void join() {
        // given
        Member member = new Member();
        member.setName("hyungyu");

        // when
        Long savedId = memberService.join(member);

        // then
        Member findMember = memberService.findOne(savedId).get();
        assertThat(findMember.getName()).isEqualTo(findMember.getName());
    }

    @Test
    @DisplayName("MemberService 회원가입 중복 예외 테스트")
    void joinException() {
        // given
        Member member1 = new Member();
        member1.setName("현규");

        Member member2 = new Member();
        member2.setName("현규");

        // when
        Long savedId1 = memberService.join(member1);

        // then
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> memberService.join(member2));

        assertThat(e.getMessage()).isEqualTo("이미 존재하는 회원입니다.");

    }
}