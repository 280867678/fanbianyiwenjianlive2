package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/ImagePreviewFragment$Companion;", "", "()V", "newFragment", "Landroidx/fragment/app/Fragment;", "index", "", "url", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImagePreviewFragment$Companion {
    private ImagePreviewFragment$Companion() {
    }

    @NotNull
    public final Fragment newFragment(@Nullable String str, @Nullable String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("key", str);
        bundle.putString("url", str2);
        str = new ImagePreviewFragment();
        str.setArguments(bundle);
        return str;
    }
}
