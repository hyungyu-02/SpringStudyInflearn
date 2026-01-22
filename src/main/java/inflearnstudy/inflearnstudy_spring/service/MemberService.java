package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Member;
import inflearnstudy.inflearnstudy_spring.repository.MemberRepository;
import inflearnstudy.inflearnstudy_spring.repository.MemoryMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

//    @Autowired // 생성자 한개일 땐 스프링이 자동으로 @Autowired를 달아주고, 최신 트렌드는 이걸 생략 가능할 땐 생략하는게 트렌드임
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    /**
     * 회원가입
     */
    public Long join(Member member) {
        validateDuplicateMember(member); // 같은 이름이 있는 중복 회원 X
        memberRepository.save(member);
        return member.getId();
    }

    private void validateDuplicateMember(Member member) {
        // result가 null을 감싼 Optional이 아니라 뭔가 들어있다면
        memberRepository.findByName(member.getName()).ifPresent(m -> {
            throw new IllegalStateException("이미 존재하는 회원입니다.");
        });
    }

    /**
     * 회원 조회
     */
    public List<Member> findMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> findOne(Long memberId) {
        return memberRepository.findById(memberId);
    }

}
