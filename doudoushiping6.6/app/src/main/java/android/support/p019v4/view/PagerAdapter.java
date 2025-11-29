package android.support.p019v4.view;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v4.view.PagerAdapter */
/* loaded from: classes3.dex */
public abstract class PagerAdapter {
    public static final int POSITION_NONE = -2;
    public static final int POSITION_UNCHANGED = -1;
    private final DataSetObservable mObservable = new DataSetObservable();
    private DataSetObserver mViewPagerObserver;

    @Deprecated
    public void finishUpdate(@AbstractC0208af View view) {
    }

    public abstract int getCount();

    public int getItemPosition(@AbstractC0208af Object obj) {
        return -1;
    }

    @AbstractC0209ag
    public CharSequence getPageTitle(int i) {
        return null;
    }

    public float getPageWidth(int i) {
        return 1.0f;
    }

    public abstract boolean isViewFromObject(@AbstractC0208af View view, @AbstractC0208af Object obj);

    public void restoreState(@AbstractC0209ag Parcelable parcelable, @AbstractC0209ag ClassLoader classLoader) {
    }

    @AbstractC0209ag
    public Parcelable saveState() {
        return null;
    }

    @Deprecated
    public void setPrimaryItem(@AbstractC0208af View view, int i, @AbstractC0208af Object obj) {
    }

    @Deprecated
    public void startUpdate(@AbstractC0208af View view) {
    }

    public void startUpdate(@AbstractC0208af ViewGroup viewGroup) {
        startUpdate((View) viewGroup);
    }

    @AbstractC0208af
    public Object instantiateItem(@AbstractC0208af ViewGroup viewGroup, int i) {
        return instantiateItem((View) viewGroup, i);
    }

    public void destroyItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
        destroyItem((View) viewGroup, i, obj);
    }

    public void setPrimaryItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
        setPrimaryItem((View) viewGroup, i, obj);
    }

    public void finishUpdate(@AbstractC0208af ViewGroup viewGroup) {
        finishUpdate((View) viewGroup);
    }

    @AbstractC0208af
    @Deprecated
    public Object instantiateItem(@AbstractC0208af View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void destroyItem(@AbstractC0208af View view, int i, @AbstractC0208af Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void notifyDataSetChanged() {
        synchronized (this) {
            if (this.mViewPagerObserver != null) {
                this.mViewPagerObserver.onChanged();
            }
        }
        this.mObservable.notifyChanged();
    }

    public void registerDataSetObserver(@AbstractC0208af DataSetObserver dataSetObserver) {
        this.mObservable.registerObserver(dataSetObserver);
    }

    public void unregisterDataSetObserver(@AbstractC0208af DataSetObserver dataSetObserver) {
        this.mObservable.unregisterObserver(dataSetObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setViewPagerObserver(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.mViewPagerObserver = dataSetObserver;
        }
    }
}
