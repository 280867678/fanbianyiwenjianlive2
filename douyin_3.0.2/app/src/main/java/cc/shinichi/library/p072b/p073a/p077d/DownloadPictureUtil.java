package cc.shinichi.library.p072b.p073a.p077d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.p072b.p073a.p076c.FileUtil;
import cc.shinichi.library.p072b.p073a.p076c.SingleMediaScanner;
import cc.shinichi.library.p072b.p073a.p078e.MD5Util;
import cc.shinichi.library.p072b.p073a.p079f.ToastUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.p148a.SimpleTarget;
import com.bumptech.glide.request.p149b.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.b.a.d.a */
/* loaded from: classes.dex */
public class DownloadPictureUtil {
    /* renamed from: a */
    public static void m30238a(final Context context, final String str) {
        Glide.m25503c(context).mo9404n().mo9436a(str).m25365a((RequestBuilder<File>) new SimpleTarget<File>() { // from class: cc.shinichi.library.b.a.d.a.1
            @Override // com.bumptech.glide.request.p148a.Target
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
                m30237a((File) obj, (Transition<? super File>) fVar);
            }

            @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
            /* renamed from: a */
            public void mo24329a(@Nullable Drawable drawable) {
                ToastUtil.m30205a().m30204a(context, "开始下载...");
                super.mo24329a(drawable);
            }

            @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
            /* renamed from: b */
            public void mo24158b(@Nullable Drawable drawable) {
                super.mo24158b(drawable);
                ToastUtil.m30205a().m30204a(context, "保存失败");
            }

            /* renamed from: a */
            public void m30237a(@NonNull File file, @Nullable Transition<? super File> fVar) {
                String str2;
                String str3 = Environment.getExternalStorageDirectory() + "/" + ImagePreview.m30440a().m30413f() + "/";
                try {
                    String substring = str.substring(str.lastIndexOf("/") + 1, str.length());
                    if (substring.contains(".")) {
                        substring = substring.substring(0, substring.lastIndexOf("."));
                    }
                    str2 = MD5Util.m30213a(substring);
                } catch (Exception e) {
                    e.printStackTrace();
                    str2 = System.currentTimeMillis() + "";
                }
                String str4 = str2 + "." + ImageUtil.m30222d(file.getAbsolutePath());
                FileUtil.m30268l(str3 + str4);
                if (FileUtil.m30340a(file, str3, str4)) {
                    ToastUtil.m30205a().m30204a(context, "成功保存到 ".concat(str3).concat(str4));
                    new SingleMediaScanner(context, str3.concat(str4), new SingleMediaScanner.AbstractC1241a() { // from class: cc.shinichi.library.b.a.d.a.1.1
                        @Override // cc.shinichi.library.p072b.p073a.p076c.SingleMediaScanner.AbstractC1241a
                        /* renamed from: a */
                        public void mo30236a() {
                        }
                    });
                    return;
                }
                ToastUtil.m30205a().m30204a(context, "保存失败");
            }
        });
    }
}
