package cd;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.view.ActionProvider;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22807 implements SupportMenu {
    private static final String TAG = "MenuBuilder";

    /* renamed from: ̗̖̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final String f69000 = "android:menu:expandedactionview";

    /* renamed from: ̗̖̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    private static final String f69001 = "android:menu:presenters";

    /* renamed from: ̗̖̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private static final String f69002 = "android:menu:actionviewstates";

    /* renamed from: ̗̙̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    private static final int[] f69003 = {1, 4, 5, 3, 2, 0};
    private final Context mContext;
    private final Resources mResources;

    /* renamed from: ̗̖̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    CharSequence f69006;

    /* renamed from: ̗̖̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69007;

    /* renamed from: ̗̖̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean f69008;

    /* renamed from: ̗̖̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    View f69009;

    /* renamed from: ̗̖̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69010;

    /* renamed from: ̗̖̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    private ContextMenu.ContextMenuInfo f69013;

    /* renamed from: ̗̖̙̗̙̖̗  reason: not valid java name and contains not printable characters */
    Drawable f69017;

    /* renamed from: ̗̖̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private AbstractC22814 f69019;

    /* renamed from: ̗̙̙̗̗̖̙  reason: not valid java name and contains not printable characters */
    private SparseArray<Parcelable> f69025;

    /* renamed from: ̗̙̙̗̗̙̙  reason: not valid java name and contains not printable characters */
    private C22817 f69026;

    /* renamed from: ̗̖̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private int f69005 = 0;

    /* renamed from: ̗̙̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69024 = false;

    /* renamed from: ̗̖̙̗̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69016 = false;

    /* renamed from: ̗̖̙̗̙̗̙  reason: not valid java name and contains not printable characters */
    private boolean f69018 = false;

    /* renamed from: ̗̖̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69011 = false;

    /* renamed from: ̗̙̙̗̖̗̖  reason: not valid java name and contains not printable characters */
    private boolean f69022 = false;

    /* renamed from: ̗̖̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    private ArrayList<C22817> f69012 = new ArrayList<>();

    /* renamed from: ̗̙̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    private CopyOnWriteArrayList<WeakReference<AbstractC22750>> f69020 = new CopyOnWriteArrayList<>();
    private ArrayList<C22817> mItems = new ArrayList<>();

    /* renamed from: ̗̙̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private ArrayList<C22817> f69021 = new ArrayList<>();

    /* renamed from: ̗̖̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f69015 = true;

    /* renamed from: ̗̙̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    private ArrayList<C22817> f69023 = new ArrayList<>();

    /* renamed from: ̗̖̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private ArrayList<C22817> f69014 = new ArrayList<>();

    /* renamed from: ̗̖̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69004 = true;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̖̗̗̗̖ */
    public String mo73171() {
        return CryptoBox.decrypt("CC122F0436878C5019EDC362DCA7986DCB8744E21871AF34429F619C8EDE7267");
    }

    /* renamed from: ̙̗̗̗̙ */
    public C22807 mo73175() {
        return this;
    }

    public C22807(Context context) {
        this.mContext = context;
        this.mResources = context.getResources();
        m73199(true);
    }

    /* renamed from: ̖̖̖̖  reason: not valid java name and contains not printable characters */
    public C22807 m73202(int i) {
        this.f69005 = i;
        return this;
    }

    /* renamed from: ̗ */
    public void m69062(AbstractC22750 r2) {
        m69061(r2, this.mContext);
    }

    /* renamed from: ̗ */
    public void m69061(AbstractC22750 r3, Context context) {
        this.f69020.add(new WeakReference<>(r3));
        r3.mo69077(context, this);
        this.f69004 = true;
    }

    /* renamed from: ̖ */
    public void m69073(AbstractC22750 r4) {
        Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
        while (it2.hasNext()) {
            WeakReference<AbstractC22750> next = it2.next();
            AbstractC22750 r2 = next.get();
            if (r2 == null || r2 == r4) {
                this.f69020.remove(next);
            }
        }
    }

    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    private void m73200(boolean z) {
        if (!this.f69020.isEmpty()) {
            m73212();
            Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
            while (it2.hasNext()) {
                WeakReference<AbstractC22750> next = it2.next();
                AbstractC22750 r2 = next.get();
                if (r2 == null) {
                    this.f69020.remove(next);
                } else {
                    r2.mo72931(z);
                }
            }
            m73217();
        }
    }

    /* renamed from: ̗ */
    private boolean m69060(SubMenuC22769 r4, AbstractC22750 r5) {
        boolean z = false;
        if (this.f69020.isEmpty()) {
            return false;
        }
        if (r5 != null) {
            z = r5.mo69076(r4);
        }
        Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
        while (it2.hasNext()) {
            WeakReference<AbstractC22750> next = it2.next();
            AbstractC22750 r2 = next.get();
            if (r2 == null) {
                this.f69020.remove(next);
            } else if (!z) {
                z = r2.mo69076(r4);
            }
        }
        return z;
    }

    private void dispatchSaveInstanceState(Bundle bundle) {
        Parcelable onSaveInstanceState;
        if (!this.f69020.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
            while (it2.hasNext()) {
                WeakReference<AbstractC22750> next = it2.next();
                AbstractC22750 r3 = next.get();
                if (r3 == null) {
                    this.f69020.remove(next);
                } else {
                    int id = r3.getId();
                    if (id > 0 && (onSaveInstanceState = r3.onSaveInstanceState()) != null) {
                        sparseArray.put(id, onSaveInstanceState);
                    }
                }
            }
            bundle.putSparseParcelableArray(CryptoBox.decrypt("CC122F0436878C5025DD9945177287F2851AB8CB7F63696A"), sparseArray);
        }
    }

    private void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(CryptoBox.decrypt("CC122F0436878C5025DD9945177287F2851AB8CB7F63696A"));
        if (sparseParcelableArray != null && !this.f69020.isEmpty()) {
            Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
            while (it2.hasNext()) {
                WeakReference<AbstractC22750> next = it2.next();
                AbstractC22750 r2 = next.get();
                if (r2 == null) {
                    this.f69020.remove(next);
                } else {
                    int id = r2.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        r2.onRestoreInstanceState(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: ̗ */
    public void m69066(Bundle bundle) {
        dispatchSaveInstanceState(bundle);
    }

    /* renamed from: ̖ */
    public void m69074(Bundle bundle) {
        dispatchRestoreInstanceState(bundle);
    }

    /* renamed from: ̗̙ */
    public void m69050(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(CryptoBox.decrypt("CC122F0436878C50D87D147FF4CE11415899085A9B3454B12D3B814B6E887924"), item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC22769) item.getSubMenu()).m69050(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo73171(), sparseArray);
        }
    }

    /* renamed from: ̗̗ */
    public void m69053(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo73171());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuC22769) item.getSubMenu()).m69053(bundle);
                }
            }
            int i2 = bundle.getInt(CryptoBox.decrypt("CC122F0436878C50D87D147FF4CE11415899085A9B3454B12D3B814B6E887924"));
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* renamed from: ̗ */
    public void mo69059(AbstractC22814 r1) {
        this.f69019 = r1;
    }

    /* renamed from: ̗ */
    protected MenuItem m69068(int i, int i2, int i3, CharSequence charSequence) {
        int i4 = m73201(i3);
        C22817 r9 = m69069(i, i2, i3, i4, charSequence, this.f69005);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f69013;
        if (contextMenuInfo != null) {
            r9.m68986(contextMenuInfo);
        }
        ArrayList<C22817> arrayList = this.mItems;
        arrayList.add(m69058(arrayList, i4), r9);
        m73208(true);
        return r9;
    }

    /* renamed from: ̗ */
    private C22817 m69069(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C22817(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m69068(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m69068(0, 0, 0, this.mResources.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m69068(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m69068(i, i2, i3, this.mResources.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.mResources.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C22817 r1 = (C22817) m69068(i, i2, i3, charSequence);
        SubMenuC22769 r2 = new SubMenuC22769(this.mContext, this, r1);
        r1.m68982(r2);
        return r2;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.mResources.getString(i4));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i5 = 0; i5 < size; i5++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i5);
            Intent intent2 = new Intent(resolveInfo.specificIndex < 0 ? intent : intentArr[resolveInfo.specificIndex]);
            intent2.setComponent(new ComponentName(resolveInfo.activityInfo.applicationInfo.packageName, resolveInfo.activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && resolveInfo.specificIndex >= 0) {
                menuItemArr[resolveInfo.specificIndex] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m69054(m73206(i), true);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int i2 = m73203(i);
        if (i2 >= 0) {
            int size = this.mItems.size() - i2;
            int i3 = 0;
            while (true) {
                i3++;
                if (i3 >= size || this.mItems.get(i2).getGroupId() != i) {
                    break;
                }
                m69054(i2, false);
            }
            m73208(true);
        }
    }

    /* renamed from: ̗̗ */
    private void m69054(int i, boolean z) {
        if (i >= 0 && i < this.mItems.size()) {
            this.mItems.remove(i);
            if (z) {
                m73208(true);
            }
        }
    }

    /* renamed from: ̖̖̗̗  reason: not valid java name and contains not printable characters */
    public void m73204(int i) {
        m69054(i, true);
    }

    public void clearAll() {
        this.f69024 = true;
        clear();
        clearHeader();
        this.f69024 = false;
        this.f69016 = false;
        this.f69018 = false;
        m73208(true);
    }

    @Override // android.view.Menu
    public void clear() {
        C22817 r0 = this.f69026;
        if (r0 != null) {
            mo69056(r0);
        }
        this.mItems.clear();
        m73208(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public void m69049(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        m73212();
        for (int i = 0; i < size; i++) {
            C22817 r4 = this.mItems.get(i);
            if (r4.getGroupId() == groupId && r4.m73265() && r4.isCheckable()) {
                r4.m73252(r4 == menuItem);
            }
        }
        m73217();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C22817 r2 = this.mItems.get(i2);
            if (r2.getGroupId() == i) {
                r2.m73255(z2);
                r2.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.mItems.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C22817 r4 = this.mItems.get(i2);
            if (r4.getGroupId() == i && r4.m73250(z)) {
                z2 = true;
            }
        }
        if (z2) {
            m73208(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C22817 r2 = this.mItems.get(i2);
            if (r2.getGroupId() == i) {
                r2.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f69010) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.mItems.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            C22817 r2 = this.mItems.get(i2);
            if (r2.getItemId() == i) {
                return r2;
            }
            if (r2.hasSubMenu() && (findItem = r2.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: ̖̙̗̙  reason: not valid java name and contains not printable characters */
    public int m73206(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.mItems.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: ̖̖̗̖  reason: not valid java name and contains not printable characters */
    public int m73203(int i) {
        return m73218(i, 0);
    }

    /* renamed from: ̙̗̗  reason: not valid java name and contains not printable characters */
    public int m73218(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.mItems.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public int size() {
        return this.mItems.size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.mItems.get(i);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m69055(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f69008 = z;
        m73208(false);
    }

    /* renamed from: ̙̙̗̗  reason: not valid java name and contains not printable characters */
    private static int m73201(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f69003;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("198C0C54FEE0F04AAEF768C14ED5D9F700FADCE1D73DB0397CE7336E07A611E678B2F50509ADEAB07F176448C521EC4B"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̗̗̖̖ */
    public boolean mo73170() {
        return this.f69008;
    }

    /* renamed from: ̙̗̖ */
    public void mo73173(boolean z) {
        if (this.f69007 != z) {
            m73199(z);
            m73208(false);
        }
    }

    /* renamed from: ̖̖̖  reason: not valid java name and contains not printable characters */
    private void m73199(boolean z) {
        boolean z2 = true;
        if (!z || this.mResources.getConfiguration().keyboard == 1 || !this.mResources.getBoolean(C22896.abc_config_showMenuShortcutsWhenKeyboardPresent)) {
            z2 = false;
        }
        this.f69007 = z2;
    }

    /* renamed from: ̙̗̗̖̗ */
    public boolean mo73174() {
        return this.f69007;
    }

    Resources getResources() {
        return this.mResources;
    }

    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗ */
    public boolean mo69052(C22807 r2, MenuItem menuItem) {
        AbstractC22814 r0 = this.f69019;
        return r0 != null && r0.mo68812(r2, menuItem);
    }

    /* renamed from: ̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    public void m73219() {
        AbstractC22814 r0 = this.f69019;
        if (r0 != null) {
            r0.mo68813(this);
        }
    }

    /* renamed from: ̗ */
    private static int m69058(ArrayList<C22817> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).getOrdering() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C22817 r1 = m69055(i, keyEvent);
        boolean z = r1 != null ? m69064(r1, i2) : false;
        if ((i2 & 2) != 0) {
            m73214(true);
        }
        return z;
    }

    /* renamed from: ̗ */
    void m69057(List<C22817> list, int i, KeyEvent keyEvent) {
        boolean z = mo73170();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.mItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                C22817 r7 = this.mItems.get(i2);
                if (r7.hasSubMenu()) {
                    ((C22807) r7.getSubMenu()).m69057(list, i, keyEvent);
                }
                char alphabeticShortcut = z ? r7.getAlphabeticShortcut() : r7.getNumericShortcut();
                if (((modifiers & SupportMenu.SUPPORTED_MODIFIERS_MASK) == ((z ? r7.getAlphabeticModifiers() : r7.getNumericModifiers()) & SupportMenu.SUPPORTED_MODIFIERS_MASK)) && alphabeticShortcut != 0 && ((alphabeticShortcut == keyData.meta[0] || alphabeticShortcut == keyData.meta[2] || (z && alphabeticShortcut == '\b' && i == 67)) && r7.isEnabled())) {
                    list.add(r7);
                }
            }
        }
    }

    /* renamed from: ̗̗ */
    C22817 m69055(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<C22817> arrayList = this.f69012;
        arrayList.clear();
        m69057(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean z = mo73170();
        for (int i2 = 0; i2 < size; i2++) {
            C22817 r7 = arrayList.get(i2);
            if (z) {
                c = r7.getAlphabeticShortcut();
            } else {
                c = r7.getNumericShortcut();
            }
            if ((c == keyData.meta[0] && (metaState & 2) == 0) || ((c == keyData.meta[2] && (metaState & 2) != 0) || (z && c == '\b' && i == 67))) {
                return r7;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m69064(findItem(i), i2);
    }

    /* renamed from: ̗ */
    public boolean m69064(MenuItem menuItem, int i) {
        return m69063(menuItem, (AbstractC22750) null, i);
    }

    /* renamed from: ̗ */
    public boolean m69063(MenuItem menuItem, AbstractC22750 r8, int i) {
        C22817 r7 = (C22817) menuItem;
        if (r7 == null || !r7.isEnabled()) {
            return false;
        }
        boolean z = r7.m73251();
        ActionProvider supportActionProvider = r7.getSupportActionProvider();
        boolean z2 = supportActionProvider != null && supportActionProvider.hasSubMenu();
        if (r7.m73263()) {
            z |= r7.expandActionView();
            if (z) {
                m73214(true);
            }
        } else if (r7.hasSubMenu() || z2) {
            if ((i & 4) == 0) {
                m73214(false);
            }
            if (!r7.hasSubMenu()) {
                r7.m68982(new SubMenuC22769(getContext(), this, r7));
            }
            SubMenuC22769 r72 = (SubMenuC22769) r7.getSubMenu();
            if (z2) {
                supportActionProvider.onPrepareSubMenu(r72);
            }
            z |= m69060(r72, r8);
            if (!z) {
                m73214(true);
            }
        } else if ((i & 1) == 0) {
            m73214(true);
        }
        return z;
    }

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    public final void m73214(boolean z) {
        if (!this.f69022) {
            this.f69022 = true;
            Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
            while (it2.hasNext()) {
                WeakReference<AbstractC22750> next = it2.next();
                AbstractC22750 r2 = next.get();
                if (r2 == null) {
                    this.f69020.remove(next);
                } else {
                    r2.mo69079(this, z);
                }
            }
            this.f69022 = false;
        }
    }

    @Override // android.view.Menu
    public void close() {
        m73214(true);
    }

    /* renamed from: ̗̖̙̙  reason: not valid java name and contains not printable characters */
    public void m73208(boolean z) {
        if (!this.f69024) {
            if (z) {
                this.f69015 = true;
                this.f69004 = true;
            }
            m73200(z);
            return;
        }
        this.f69016 = true;
        if (z) {
            this.f69018 = true;
        }
    }

    /* renamed from: ̗̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73212() {
        if (!this.f69024) {
            this.f69024 = true;
            this.f69016 = false;
            this.f69018 = false;
        }
    }

    /* renamed from: ̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    public void m73217() {
        this.f69024 = false;
        if (this.f69016) {
            this.f69016 = false;
            m73208(this.f69018);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public void m69072(C22817 r1) {
        this.f69015 = true;
        m73208(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public void m69048(C22817 r1) {
        this.f69004 = true;
        m73208(true);
    }

    @AbstractC22905
    /* renamed from: ̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    public ArrayList<C22817> m73216() {
        if (!this.f69015) {
            return this.f69021;
        }
        this.f69021.clear();
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            C22817 r3 = this.mItems.get(i);
            if (r3.isVisible()) {
                this.f69021.add(r3);
            }
        }
        this.f69015 = false;
        this.f69004 = true;
        return this.f69021;
    }

    /* renamed from: ̗̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73210() {
        ArrayList<C22817> arrayList = m73216();
        if (this.f69004) {
            Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                WeakReference<AbstractC22750> next = it2.next();
                AbstractC22750 r5 = next.get();
                if (r5 == null) {
                    this.f69020.remove(next);
                } else {
                    z |= r5.mo72932();
                }
            }
            if (z) {
                this.f69023.clear();
                this.f69014.clear();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    C22817 r4 = arrayList.get(i);
                    if (r4.m73261()) {
                        this.f69023.add(r4);
                    } else {
                        this.f69014.add(r4);
                    }
                }
            } else {
                this.f69023.clear();
                this.f69014.clear();
                this.f69014.addAll(m73216());
            }
            this.f69004 = false;
        }
    }

    /* renamed from: ̗̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    public ArrayList<C22817> m73209() {
        m73210();
        return this.f69023;
    }

    /* renamed from: ̙̗̗̙̙  reason: not valid java name and contains not printable characters */
    public ArrayList<C22817> m73223() {
        m73210();
        return this.f69014;
    }

    public void clearHeader() {
        this.f69017 = null;
        this.f69006 = null;
        this.f69009 = null;
        m73208(false);
    }

    /* renamed from: ̗ */
    private void m69067(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = getResources();
        if (view != null) {
            this.f69009 = view;
            this.f69006 = null;
            this.f69017 = null;
        } else {
            if (i > 0) {
                this.f69006 = resources.getText(i);
            } else if (charSequence != null) {
                this.f69006 = charSequence;
            }
            if (i2 > 0) {
                this.f69017 = ContextCompat.getDrawable(getContext(), i2);
            } else if (drawable != null) {
                this.f69017 = drawable;
            }
            this.f69009 = null;
        }
        m73208(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̙̙ */
    public C22807 m69047(CharSequence charSequence) {
        m69067(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̙̙̗̖  reason: not valid java name and contains not printable characters */
    public C22807 m73224(int i) {
        m69067(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̖̗ */
    public C22807 m69070(Drawable drawable) {
        m69067(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̙̗̖̙  reason: not valid java name and contains not printable characters */
    public C22807 m73215(int i) {
        m69067(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̖̖ */
    public C22807 m69071(View view) {
        m69067(0, null, 0, null, view);
        return this;
    }

    /* renamed from: ̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    public CharSequence m73222() {
        return this.f69006;
    }

    /* renamed from: ̗̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    public Drawable m73211() {
        return this.f69017;
    }

    /* renamed from: ̗̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    public View m73213() {
        return this.f69009;
    }

    /* renamed from: ̗ */
    public void m69065(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f69013 = contextMenuInfo;
    }

    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    public void m73205(boolean z) {
        this.f69011 = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̗̗̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73221() {
        return this.f69011;
    }

    /* renamed from: ̗̗ */
    public boolean mo69051(C22817 r5) {
        boolean z = false;
        if (this.f69020.isEmpty()) {
            return false;
        }
        m73212();
        Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
        while (it2.hasNext()) {
            WeakReference<AbstractC22750> next = it2.next();
            AbstractC22750 r3 = next.get();
            if (r3 == null) {
                this.f69020.remove(next);
            } else {
                z = r3.mo69075(this, r5);
                if (z) {
                    break;
                }
            }
        }
        m73217();
        if (z) {
            this.f69026 = r5;
        }
        return z;
    }

    /* renamed from: ̗̖ */
    public boolean mo69056(C22817 r5) {
        boolean z = false;
        if (this.f69020.isEmpty() || this.f69026 != r5) {
            return false;
        }
        m73212();
        Iterator<WeakReference<AbstractC22750>> it2 = this.f69020.iterator();
        while (it2.hasNext()) {
            WeakReference<AbstractC22750> next = it2.next();
            AbstractC22750 r3 = next.get();
            if (r3 == null) {
                this.f69020.remove(next);
            } else {
                z = r3.mo69080(this, r5);
                if (z) {
                    break;
                }
            }
        }
        m73217();
        if (z) {
            this.f69026 = null;
        }
        return z;
    }

    /* renamed from: ̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    public C22817 m73220() {
        return this.f69026;
    }

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73207(boolean z) {
        this.f69010 = z;
    }
}
