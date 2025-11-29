package com.niming.weipa.p274ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.PhotosSearchTypeModel;
import com.niming.weipa.p274ui.focus_on.PrivatePhotosListFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "dataType", "", "Lcom/niming/weipa/model/PhotosSearchTypeModel;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "getDataType", "()Ljava/util/List;", "setDataType", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends PhotosSearchTypeModel> f27469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivatePhotosAdapter(@NotNull List<? extends PhotosSearchTypeModel> dataType, @NotNull FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(dataType, "dataType");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.f27469e = dataType;
    }

    /* renamed from: a */
    public final void m8438a(@NotNull List<? extends PhotosSearchTypeModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f27469e = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<PhotosSearchTypeModel> m8437d() {
        return this.f27469e;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        if (i == 0) {
            return PrivatePhotosListFragment.f27607j.m8155a("");
        }
        PrivatePhotosListFragment.C5048a aVar = PrivatePhotosListFragment.f27607j;
        String images_type = ((PhotosSearchTypeModel) this.f27469e.get(i)).getImages_type();
        Intrinsics.checkExpressionValueIsNotNull(images_type, "dataType[position].images_type");
        return aVar.m8155a(images_type);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27469e.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return ((PhotosSearchTypeModel) this.f27469e.get(i)).getImages_type();
    }
}
