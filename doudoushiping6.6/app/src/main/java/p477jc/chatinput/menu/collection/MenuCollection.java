package p477jc.chatinput.menu.collection;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import java.util.HashMap;
import p477jc.chatinput.utils.SimpleCommonUtils;

/* renamed from: jc.chatinput.menu.collection.MenuCollection */
/* loaded from: classes.dex */
public class MenuCollection extends HashMap<String, View> {
    public static final String TAG = SimpleCommonUtils.formatTag(MenuCollection.class.getSimpleName());
    protected Context mContext;
    protected LayoutInflater mInflater;
    private MenuCollectionChangedListener mMenuCollectionChangedListener;

    /* renamed from: jc.chatinput.menu.collection.MenuCollection$MenuCollectionChangedListener */
    /* loaded from: classes.dex */
    public interface MenuCollectionChangedListener {
        void addMenu(String str, View view);
    }

    public MenuCollection(Context context) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addMenu(String str, View view) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "Collection custom menu failed,tag is empty.");
        } else if (containsKey(str)) {
            String str2 = TAG;
            Log.e(str2, "Collection custom menu failed,Tag " + str + " has been used already！");
        } else {
            view.setTag(str);
            MenuCollectionChangedListener menuCollectionChangedListener = this.mMenuCollectionChangedListener;
            if (menuCollectionChangedListener != null) {
                menuCollectionChangedListener.addMenu(str, view);
            }
            put(str, view);
        }
    }

    public void setMenuCollectionChangedListener(MenuCollectionChangedListener menuCollectionChangedListener) {
        this.mMenuCollectionChangedListener = menuCollectionChangedListener;
    }
}
