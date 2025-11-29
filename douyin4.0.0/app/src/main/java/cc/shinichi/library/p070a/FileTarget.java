package cc.shinichi.library.p070a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p155a.SizeReadyCallback;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.a.a */
/* loaded from: classes.dex */
public class FileTarget implements Target<File> {
    @Override // com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public Request mo27463a() {
        return null;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27462a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27460a(@Nullable Request dVar) {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7038a(@NonNull File file, @Nullable Transition<? super File> fVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo7037b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo27457b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27461a(@NonNull SizeReadyCallback oVar) {
        oVar.mo27294a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
