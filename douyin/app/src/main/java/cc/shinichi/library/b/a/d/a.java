package cc.shinichi.library.b.a.d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.b.a.c.b;
import com.bumptech.glide.c;
import com.bumptech.glide.h;
import com.bumptech.glide.request.k.n;
import com.bumptech.glide.request.l.f;
import java.io.File;

/* compiled from: DownloadPictureUtil.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: DownloadPictureUtil.java */
    /* renamed from: cc.shinichi.library.b.a.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0107a extends n<File> {
        final /* synthetic */ Context r0;
        final /* synthetic */ String s0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadPictureUtil.java */
        /* renamed from: cc.shinichi.library.b.a.d.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0108a implements b.a {
            C0108a() {
            }

            @Override // cc.shinichi.library.b.a.c.b.a
            public void a() {
            }
        }

        C0107a(Context context, String str) {
            this.r0 = context;
            this.s0 = str;
        }

        @Override // com.bumptech.glide.request.k.p
        public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable f fVar) {
            a((File) obj, (f<? super File>) fVar);
        }

        @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
        public void b(@Nullable Drawable drawable) {
            cc.shinichi.library.b.a.f.b.a().b(this.r0, "开始下载...");
            super.b(drawable);
        }

        @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
        public void a(@Nullable Drawable drawable) {
            super.a(drawable);
            cc.shinichi.library.b.a.f.b.a().b(this.r0, "保存失败");
        }

        public void a(@NonNull File file, @Nullable f<? super File> fVar) {
            String str;
            String str2 = Environment.getExternalStorageDirectory() + "/" + ImagePreview.x().g() + "/";
            try {
                String substring = this.s0.substring(this.s0.lastIndexOf("/") + 1, this.s0.length());
                if (substring.contains(".")) {
                    substring = substring.substring(0, substring.lastIndexOf("."));
                }
                str = cc.shinichi.library.b.a.e.a.a(substring);
            } catch (Exception e) {
                e.printStackTrace();
                str = System.currentTimeMillis() + "";
            }
            String str3 = str + "." + b.b(file.getAbsolutePath());
            cc.shinichi.library.b.a.c.a.a(str2 + str3);
            if (cc.shinichi.library.b.a.c.a.a(file, str2, str3)) {
                cc.shinichi.library.b.a.f.b.a().b(this.r0, "成功保存到 ".concat(str2).concat(str3));
                new b(this.r0, str2.concat(str3), new C0108a());
                return;
            }
            cc.shinichi.library.b.a.f.b.a().b(this.r0, "保存失败");
        }
    }

    public static void a(Context context, String str) {
        c.e(context).g().a(str).b((h<File>) new C0107a(context, str));
    }
}
