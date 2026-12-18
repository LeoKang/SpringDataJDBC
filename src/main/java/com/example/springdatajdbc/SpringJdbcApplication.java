package com.example.springdatajdbc;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SpringJdbcApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 115 page
//        Member member = Member.builder()
//                .name("정혁")
//                .email("HyeokJung@hanbit.co.kr")
//                .age(10)
//                .build();
//        memberRepository.save(member);
//
//        member.setAge(11);
//        memberRepository.save(member);

        // 116 page
        // find all members
        var members = memberRepository.findAll();
        log.info("{}", members);

        //find member by id
        var member = memberRepository.findById(1L);
        log.info("{}", member);

        var member2 = memberRepository.findByNameContaining("윤");
        log.info("{}", member2);

        var memberTeenAge = memberRepository.findTeenAge();
        log.info("{}", memberTeenAge);

        var memberAgeRange = memberRepository.findByAgeRange(9, 12);
        log.info("{}", memberAgeRange);
    }
}
