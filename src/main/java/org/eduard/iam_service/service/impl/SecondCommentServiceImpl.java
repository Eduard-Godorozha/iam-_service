package org.eduard.iam_service.service.impl;

import org.eduard.iam_service.service.CommentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service("advancedCommentServiceImpl")
public class SecondCommentServiceImpl implements CommentService {

    private final List<String> comments = new ArrayList<>();

    @Override
    public void createComment(String commentContent) {
        String advancedComment = "[" + LocalDateTime.now() + "] " + commentContent.toUpperCase();
        comments.add(commentContent);
        System.out.println("Advancing comment created " + advancedComment);
    }
}
