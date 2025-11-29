package com.luck.picture.lib;

import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.luck.picture.lib.-$$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU implements Comparator {
    public static final /* synthetic */ $$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU INSTANCE = new $$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU();

    private /* synthetic */ $$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return PictureBaseActivity.lambda$sortFolder$1((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
    }
}
