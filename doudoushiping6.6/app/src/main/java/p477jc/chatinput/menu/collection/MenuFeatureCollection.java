package p477jc.chatinput.menu.collection;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import p477jc.chatinput.menu.view.MenuFeature;

/* renamed from: jc.chatinput.menu.collection.MenuFeatureCollection */
/* loaded from: classes.dex */
public class MenuFeatureCollection extends MenuCollection {
    public MenuFeatureCollection(Context context) {
        super(context);
    }

    public void addMenuFeature(String str, int i) {
        if (i == -1) {
            String str2 = TAG;
            Log.i(str2, "Menu feature with tag" + str + " will not be added.");
            return;
        }
        addMenuFeature(str, this.mInflater.inflate(i, (ViewGroup) null));
    }

    public void addMenuFeature(String str, View view) {
        if (view == null) {
            String str2 = TAG;
            Log.i(str2, "Menu feature with tag" + str + " will not be added.");
        } else if (view instanceof MenuFeature) {
            view.setVisibility(8);
            addMenu(str, view);
        } else {
            Log.e(TAG, "Collection menu feature failed exception!");
        }
    }
}
