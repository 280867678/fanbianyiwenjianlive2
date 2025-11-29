package cc.shinichi.library.p029b.p033d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.p028a.C1014a;
import cc.shinichi.library.p029b.p032c.C1022a;
import cc.shinichi.library.p029b.p032c.C1029b;
import cc.shinichi.library.p029b.p035f.C1037b;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.transition.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.b.d.a */
/* loaded from: classes2.dex */
public class C1031a {
    /* renamed from: a */
    public static void m70144a(final Context context, String str) {
        Glide.with(context).downloadOnly().load(str).into((RequestBuilder<File>) new C1014a() { // from class: cc.shinichi.library.b.d.a.1
            @Override // cc.shinichi.library.p028a.C1014a, com.bumptech.glide.request.target.Target
            public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                super.onLoadStarted(drawable);
                C1037b.m70112a().m70111a(context, "开始下载...");
                super.onLoadStarted(drawable);
            }

            @Override // cc.shinichi.library.p028a.C1014a, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                super.onLoadFailed(drawable);
                C1037b.m70112a().m70111a(context, "保存失败");
            }

            @Override // cc.shinichi.library.p028a.C1014a
            /* renamed from: a */
            public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                super.onResourceReady(file, transition);
                String f = ImagePreview.m70337a().m70310f();
                String str2 = (System.currentTimeMillis() + "") + "." + C1034b.m70129d(file.getAbsolutePath());
                String str3 = Environment.getExternalStorageDirectory() + "/" + f + "/";
                C1022a.m70174l(str3 + str2);
                if (C1022a.m70246a(file, str3, str2)) {
                    C1037b.m70112a().m70111a(context, "成功保存到 ".concat(str3));
                    new C1029b(context, str3.concat(str2), new C1029b.AbstractC1030a() { // from class: cc.shinichi.library.b.d.a.1.1
                        @Override // cc.shinichi.library.p029b.p032c.C1029b.AbstractC1030a
                        /* renamed from: a */
                        public void mo70143a() {
                        }
                    });
                    return;
                }
                C1037b.m70112a().m70111a(context, "保存失败");
            }
        });
    }
}
