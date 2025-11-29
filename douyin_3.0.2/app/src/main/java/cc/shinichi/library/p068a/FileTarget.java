package cc.shinichi.library.p068a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p148a.SizeReadyCallback;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.a.a */
/* loaded from: classes.dex */
public class FileTarget implements Target<File> {
    @Override // com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public Request mo24330a() {
        return null;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24329a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24327a(@Nullable Request dVar) {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7619a(@NonNull File file, @Nullable Transition<? super File> fVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24158b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24324b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24328a(@NonNull SizeReadyCallback oVar) {
        oVar.mo24161a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
