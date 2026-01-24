package inflearnstudy.inflearnstudy_spring.controller;

import inflearnstudy.inflearnstudy_spring.domain.Member;
import inflearnstudy.inflearnstudy_spring.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MemberController {

    private final MemberService memberService;

    @Autowired
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
//        System.out.println("memberService's class = " + memberService.getClass());
        // AOP가 어떻게 동작하는지 알아보기 위해 클래스를 찍어봄
        // "프록시"라는 가짜 스프링 빈을 앞단에 세우고 프록시에서 joinPoint.proceed()가 호출되면 그때 진짜 스프링 빈이 나타나서 일을 수행함
    }

    @GetMapping("/members/new")
    public String createForm() {
        return "members/createMemberForm";
    }

    @PostMapping("/members/new")
    public String create(MemberForm form) {
        Member member = new Member();
        member.setName(form.getName());
//        System.out.println("member's name = " + member.getName());

        memberService.join(member);

        return "redirect:/";
    }

    @GetMapping("/members")
    public String list(Model model) {
        List<Member> members = memberService.findMembers();
        model.addAttribute("members", members);
        return "members/memberList";
    }

}
