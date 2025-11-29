package com.ogaclejapan.smarttablayout.utils.v4;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ogaclejapan.smarttablayout.utils.PagerItem;

public class FragmentPagerItem extends PagerItem {
    private static final String KEY_POSITION = "FragmentPagerItem:Position";
    private static final String TAG = "FragmentPagerItem";
    private final Bundle args;
    private final String className;

    protected FragmentPagerItem(CharSequence charSequence, float f, String str, Bundle bundle) {
        super(charSequence, f);
        this.className = str;
        this.args = bundle;
    }

    public static FragmentPagerItem of(CharSequence charSequence, Class<? extends Fragment> cls) {
        return of(charSequence, 1.0f, (Class) cls);
    }

    public static FragmentPagerItem of(CharSequence charSequence, Class<? extends Fragment> cls, Bundle bundle) {
        return of(charSequence, 1.0f, cls, bundle);
    }

    public static FragmentPagerItem of(CharSequence charSequence, float f, Class<? extends Fragment> cls) {
        return of(charSequence, f, cls, new Bundle());
    }

    public static FragmentPagerItem of(CharSequence charSequence, float f, Class<? extends Fragment> cls, Bundle bundle) {
        return new FragmentPagerItem(charSequence, f, cls.getName(), bundle);
    }

    public static boolean hasPosition(Bundle bundle) {
        return (bundle == null || bundle.containsKey(KEY_POSITION) == null) ? null : true;
    }

    public static int getPosition(Bundle bundle) {
        return hasPosition(bundle) ? bundle.getInt(KEY_POSITION) : null;
    }

    static void setPosition(Bundle bundle, int i) {
        bundle.putInt(KEY_POSITION, i);
    }

    public Fragment instantiate(Context context, int i) {
        setPosition(this.args, i);
        return Fragment.instantiate(context, this.className, this.args);
    }
}
