package com.niming.weipa.ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.PhotosSearchTypeModel;
import com.niming.weipa.ui.focus_on.a0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosAdapter.kt */
/* loaded from: classes2.dex */
public final class y extends l {
    @NotNull
    private List<? extends PhotosSearchTypeModel> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull List<? extends PhotosSearchTypeModel> dataType, @NotNull g fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(dataType, "dataType");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.o = dataType;
    }

    public final void a(@NotNull List<? extends PhotosSearchTypeModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return a0.H0.a("");
        }
        a0.a aVar = a0.H0;
        String images_type = ((PhotosSearchTypeModel) this.o.get(i)).getImages_type();
        Intrinsics.checkExpressionValueIsNotNull(images_type, "dataType[position].images_type");
        return aVar.a(images_type);
    }

    @NotNull
    public final List<PhotosSearchTypeModel> d() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return ((PhotosSearchTypeModel) this.o.get(i)).getImages_type();
    }
}
