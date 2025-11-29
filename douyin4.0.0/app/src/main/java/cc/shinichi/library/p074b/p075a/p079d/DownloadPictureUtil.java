package cc.shinichi.library.p074b.p075a.p079d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.p074b.p075a.p078c.C1440a;
import cc.shinichi.library.p074b.p075a.p078c.SingleMediaScanner;
import cc.shinichi.library.p074b.p075a.p080e.MD5Util;
import cc.shinichi.library.p074b.p075a.p081f.ToastUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.p155a.SimpleTarget;
import com.bumptech.glide.request.p156b.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.b.a.d.a */
/* loaded from: classes.dex */
public class DownloadPictureUtil {
    /* renamed from: a */
    public static void m34095a(final Context context, final String str) {
        Glide.m28636c(context).mo11784n().mo11816a(str).m28498a((RequestBuilder<File>) new SimpleTarget<File>() { // from class: cc.shinichi.library.b.a.d.a.1
            @Override // com.bumptech.glide.request.p155a.Target
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo7038a(@NonNull Object obj, @Nullable Transition fVar) {
                m34094a((File) obj, (Transition<? super File>) fVar);
            }

            @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
            /* renamed from: a */
            public void mo27462a(@Nullable Drawable drawable) {
                ToastUtil.m34062a().m34061a(context, "开始下载...");
                super.mo27462a(drawable);
            }

            @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
            /* renamed from: b */
            public void mo7037b(@Nullable Drawable drawable) {
                super.mo7037b(drawable);
                ToastUtil.m34062a().m34061a(context, "保存失败");
            }

            /* renamed from: a */
            public void m34094a(@NonNull File file, @Nullable Transition<? super File> fVar) {
                String str2;
                String str3 = Environment.getExternalStorageDirectory() + "/" + ImagePreview.m34297a().m34270f() + "/";
                try {
                    String substring = str.substring(str.lastIndexOf("/") + 1, str.length());
                    if (substring.contains(".")) {
                        substring = substring.substring(0, substring.lastIndexOf("."));
                    }
                    str2 = MD5Util.m34070a(substring);
                } catch (Exception e) {
                    e.printStackTrace();
                    str2 = System.currentTimeMillis() + "";
                }
                String str4 = str2 + "." + ImageUtil.m34079d(file.getAbsolutePath());
                C1440a.m34125l(str3 + str4);
                if (C1440a.m34197a(file, str3, str4)) {
                    ToastUtil.m34062a().m34061a(context, "成功保存到 ".concat(str3).concat(str4));
                    new SingleMediaScanner(context, str3.concat(str4), new SingleMediaScanner.AbstractC1447a() { // from class: cc.shinichi.library.b.a.d.a.1.1
                        @Override // cc.shinichi.library.p074b.p075a.p078c.SingleMediaScanner.AbstractC1447a
                        /* renamed from: a */
                        public void mo34093a() {
                        }
                    });
                    return;
                }
                ToastUtil.m34062a().m34061a(context, "保存失败");
            }
        });
    }
}
