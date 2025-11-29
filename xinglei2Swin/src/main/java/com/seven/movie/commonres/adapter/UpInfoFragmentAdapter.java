package com.seven.movie.commonres.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\b\u0010\u001c\u001a\u00020\u000bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0018\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u000e\u0010\u0019\u001a\u00020'2\u0006\u0010\n\u001a\u00020\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/seven/movie/commonres/adapter/UpInfoFragmentAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "fragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "", "uid", "", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;[Ljava/lang/String;I)V", "(Landroidx/fragment/app/FragmentManager;)V", "getFragments", "()Ljava/util/List;", "setFragments", "(Ljava/util/List;)V", "getTitles", "()[Ljava/lang/String;", "setTitles", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getUid", "()Ljava/lang/Integer;", "setUid", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCount", "getItem", "position", "getItemPosition", "object", "", "getPageTitle", "", "instantiateItem", "container", "Landroid/view/ViewGroup;", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpInfoFragmentAdapter extends FragmentPagerAdapter {
    @Nullable
    private List<? extends Fragment> fragments;
    @Nullable
    private String[] titles;
    @Nullable
    private Integer uid;

    public int getItemPosition(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "object");
        return -2;
    }

    public UpInfoFragmentAdapter(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        super(fragmentManager);
        this.uid = Integer.valueOf(null);
    }

    @Nullable
    public final List<Fragment> getFragments() {
        return this.fragments;
    }

    public final void setFragments(@Nullable List<? extends Fragment> list) {
        this.fragments = list;
    }

    @Nullable
    public final String[] getTitles() {
        return this.titles;
    }

    public final void setTitles(@Nullable String[] strArr) {
        this.titles = strArr;
    }

    @Nullable
    public final Integer getUid() {
        return this.uid;
    }

    public final void setUid(@Nullable Integer num) {
        this.uid = num;
    }

    public UpInfoFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull List<? extends Fragment> list, @NotNull String[] strArr, int i) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(list, "fragments");
        Intrinsics.checkNotNullParameter(strArr, "titles");
        this(fragmentManager);
        this.fragments = list;
        this.titles = strArr;
        this.uid = Integer.valueOf(i);
    }

    public int getCount() {
        List list = this.fragments;
        return list != null ? list.size() : 0;
    }

    @NotNull
    public Fragment getItem(int i) {
        List list = this.fragments;
        if (list != null) {
            Fragment fragment = (Fragment) list.get(i);
            if (fragment != null) {
                return fragment;
            }
        }
        return new Fragment();
    }

    @Nullable
    public CharSequence getPageTitle(int i) {
        String[] strArr = this.titles;
        return strArr != null ? strArr[i] : 0;
    }

    @NotNull
    public Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "container");
        viewGroup = super.instantiateItem(viewGroup, i);
        if (viewGroup != null) {
            Fragment fragment = (Fragment) viewGroup;
            Bundle arguments = fragment.getArguments();
            int i2 = 0;
            if (i == 0) {
                if (arguments != null) {
                    i = this.uid;
                    if (i != 0) {
                        i2 = i.intValue();
                    }
                    arguments.putInt(Community.UP_ID, i2);
                }
            } else if (arguments != null) {
                i = this.uid;
                if (i != 0) {
                    i2 = i.intValue();
                }
                arguments.putInt(ApiConstant.DATA, i2);
            }
            fragment.setArguments(arguments);
            return fragment;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
    }

    public final void setUid(int i) {
        this.uid = Integer.valueOf(i);
    }
}
