package com.yszb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@SpringBootTest
public class RedisTest {
    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    public void testSetStringType() {
        // redisTemplate.opsForValue().set("name", "zhangsan");

        redisTemplate.opsForValue().set("age", "18", 20, TimeUnit.SECONDS);
    }

    @Test
    public void testGetStringType() {
        // String name = (String) redisTemplate.opsForValue().get("name");
        // System.out.println(name);

        String age = (String) redisTemplate.opsForValue().get("age");
        System.out.println(age);
    }

    @Test
    public void testSetHashType() {
        redisTemplate.opsForHash().putAll("user", Map.of("name", "xhl", "age", 18));
    }

    @Test
    public void testGetHashType() {
        Map user = redisTemplate.opsForHash().entries("user");
        System.out.println(user);
        System.out.println(user.get("name"));
        System.out.println(user.get("age"));
    }

    @Test
    public void testSetListType() {
        redisTemplate.opsForList().leftPush("list", 1);
        redisTemplate.opsForList().leftPushAll("list", 3, 5, 7);
    }

    @Test
    public void testGetListType() {
        Object first = redisTemplate.opsForList().getFirst("list");
        Object last = redisTemplate.opsForList().getLast("list");
        Object indexVal = redisTemplate.opsForList().index("list", 1); // 下标1对应的值
        Object valIndex = redisTemplate.opsForList().indexOf("list", 3); // 值3对应的下标
        List range = redisTemplate.opsForList().range("list",0, -1);
        System.out.println(first); // 7
        System.out.println(last); // 1
        System.out.println(indexVal); // 5
        System.out.println(valIndex); // 2
        System.out.println(range); // [7, 5, 3, 1]
    }

    @Test
    public void testSetSetType() {
       redisTemplate.opsForSet().add("student", 1, 2, 3, "a", 'b', "cd");
    }

    @Test
    public void testGetSetType() {
        Set student = redisTemplate.opsForSet().members("student");
        System.out.println(student);
    }

    @Test
    public void testSetZSetType() {
        redisTemplate.opsForZSet().add("score", "java", 98);
        redisTemplate.opsForZSet().add("score", "python", 95);
        redisTemplate.opsForZSet().add("score", "linux", 90);
        redisTemplate.opsForZSet().add("score", "redis", 96);
        redisTemplate.opsForZSet().add("score", "CSS", 89);

    }

    @Test
    public void testGetZSetType() {
        Set range = redisTemplate.opsForZSet().range("score",0, -1);
        Set reverseRange = redisTemplate.opsForZSet().reverseRange("score",0, -1);
        System.out.println(range);
        System.out.println(reverseRange);
    }

    @Test
    public void testSetObjectType() {
        Student stu = new Student("hxl", 18, "男");
        redisTemplate.opsForValue().set("hxlObj", stu);
    }

    @Test
    public void testGetObjectType() {
        Student stu = (Student) redisTemplate.opsForValue().get("hxlObj");
        System.out.println(stu); // Student{name='null', age=0, sex='null'} 为什么属性值不对
    }

    @Test
    public void testGenericDelete() {
        // 通用删除
        redisTemplate.delete("hxlObj");
    }

    @Test
    public void testGenericExpire() {
        // 通用过期
        redisTemplate.expire("score", 30, TimeUnit.SECONDS);
    }
}
