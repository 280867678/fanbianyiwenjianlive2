package defpackage;

import com.one.tomato.entity.CommentList;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.a;
import java.util.ArrayList;

/* compiled from: IPostCommentContact.kt */
/* renamed from: vj  reason: default package */
/* loaded from: classes.dex */
public interface vj extends a {
    void a(CommentList commentList);

    void a(CommentList commentList, int i);

    void a(PostList postList);

    void a(ResponseThrowable responseThrowable, int i);

    void a(String str, String str2);

    void c(int i);

    void c(ArrayList<CommentList> arrayList);

    void d(int i);
}
