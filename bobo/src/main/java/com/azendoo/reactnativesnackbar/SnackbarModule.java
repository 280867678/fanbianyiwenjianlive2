package com.azendoo.reactnativesnackbar;

import android.os.Build;
import android.support.design.R;
import android.support.design.widget.Snackbar;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SnackbarModule extends ReactContextBaseJavaModule {
    private static final String REACT_NAME = "RNSnackbar";
    private List<Snackbar> mActiveSnackbars = new ArrayList();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_NAME;
    }

    public SnackbarModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("LENGTH_LONG", 0);
        hashMap.put("LENGTH_SHORT", -1);
        hashMap.put("LENGTH_INDEFINITE", -2);
        return hashMap;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Callback callback) {
        try {
            ViewGroup viewGroup = (ViewGroup) getCurrentActivity().getWindow().getDecorView().findViewById(16908290);
            if (viewGroup != null) {
                this.mActiveSnackbars.clear();
                if (!viewGroup.hasWindowFocus()) {
                    Iterator<View> it2 = recursiveLoopChildren(viewGroup, new ArrayList<>()).iterator();
                    while (it2.hasNext()) {
                        displaySnackbar(it2.next(), readableMap, callback);
                    }
                    return;
                }
                displaySnackbar(viewGroup, readableMap, callback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @ReactMethod
    public void dismiss() {
        for (Snackbar snackbar : this.mActiveSnackbars) {
            if (snackbar != null) {
                snackbar.dismiss();
            }
        }
        this.mActiveSnackbars.clear();
    }

    private void displaySnackbar(View view, ReadableMap readableMap, final Callback callback) {
        Snackbar make = Snackbar.make(view, readableMap.hasKey("title") ? readableMap.getString("title") : "", readableMap.hasKey("duration") ? readableMap.getInt("duration") : -1);
        this.mActiveSnackbars.add(make);
        if (readableMap.hasKey("backgroundColor")) {
            make.getView().setBackgroundColor(readableMap.getInt("backgroundColor"));
        }
        if (readableMap.hasKey("action")) {
            AnonymousClass1 r2 = new View.OnClickListener() {
                /* class com.azendoo.reactnativesnackbar.SnackbarModule.AnonymousClass1 */
                boolean callbackWasCalled = false;

                public void onClick(View view) {
                    if (!this.callbackWasCalled) {
                        this.callbackWasCalled = true;
                        callback.invoke(new Object[0]);
                    }
                }
            };
            ReadableMap map = readableMap.getMap("action");
            make.setAction(map.getString("title"), r2);
            make.setActionTextColor(map.getInt("color"));
        }
        if (Build.VERSION.SDK_INT < 21) {
            ((TextView) make.getView().findViewById(R.id.snackbar_text)).setTextColor(-1);
        }
        make.show();
    }

    private ArrayList<View> recursiveLoopChildren(ViewGroup viewGroup, ArrayList<View> arrayList) {
        if (viewGroup.getClass().getSimpleName().equalsIgnoreCase("ReactModalHostView")) {
            arrayList.add(viewGroup.getChildAt(0));
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                recursiveLoopChildren((ViewGroup) childAt, arrayList);
            }
        }
        return arrayList;
    }
}
