package androidx.databinding;

import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class MergedDataBinderMapper extends DataBinderMapper {
    private static final String TAG = "MergedDataBinderMapper";
    private Set<Class<? extends DataBinderMapper>> mExistingMappers = new HashSet();
    private List<String> mFeatureBindingMappers = new CopyOnWriteArrayList();
    private List<DataBinderMapper> mMappers = new CopyOnWriteArrayList();

    private boolean loadFeatures() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.databinding.MergedDataBinderMapper.loadFeatures():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "unable to add feature mapper for ";
        r1 = "MergedDataBinderMapper";
        r2 = r7.mFeatureBindingMappers;
        r2 = r2.iterator();
        r3 = 0;
        r4 = r2.hasNext();
        if (r4 == 0) goto L_0x005d;
        r4 = r2.next();
        r4 = (java.lang.String) r4;
        r5 = java.lang.Class.forName(r4);
        r6 = androidx.databinding.DataBinderMapper.class;
        r6 = r6.isAssignableFrom(r5);
        if (r6 == 0) goto L_0x000b;
        r5 = r5.newInstance();
        r5 = (androidx.databinding.DataBinderMapper) r5;
        r7.addMapper(r5);
        r5 = r7.mFeatureBindingMappers;
        r5.remove(r4);
        r3 = 1;
        goto L_0x000b;
        r5 = move-exception;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r0);
        r6.append(r4);
        r4 = r6.toString();
        android.util.Log.e(r1, r4, r5);
        goto L_0x000b;
        r5 = move-exception;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r0);
        r6.append(r4);
        r4 = r6.toString();
        android.util.Log.e(r1, r4, r5);
        goto L_0x000b;
        goto L_0x000b;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.loadFeatures():boolean");
    }

    public void addMapper(DataBinderMapper dataBinderMapper) {
        if (this.mExistingMappers.add(dataBinderMapper.getClass())) {
            this.mMappers.add(dataBinderMapper);
            for (DataBinderMapper addMapper : dataBinderMapper.collectDependencies()) {
                addMapper(addMapper);
            }
        }
    }

    protected void addMapper(String str) {
        List list = this.mFeatureBindingMappers;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".DataBinderMapperImpl");
        list.add(stringBuilder.toString());
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        for (DataBinderMapper dataBinder : this.mMappers) {
            ViewDataBinding dataBinder2 = dataBinder.getDataBinder(dataBindingComponent, view, i);
            if (dataBinder2 != null) {
                return dataBinder2;
            }
        }
        return loadFeatures() ? getDataBinder(dataBindingComponent, view, i) : null;
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        for (DataBinderMapper dataBinder : this.mMappers) {
            ViewDataBinding dataBinder2 = dataBinder.getDataBinder(dataBindingComponent, viewArr, i);
            if (dataBinder2 != null) {
                return dataBinder2;
            }
        }
        return loadFeatures() ? getDataBinder(dataBindingComponent, viewArr, i) : null;
    }

    public int getLayoutId(String str) {
        for (DataBinderMapper layoutId : this.mMappers) {
            int layoutId2 = layoutId.getLayoutId(str);
            if (layoutId2 != 0) {
                return layoutId2;
            }
        }
        return loadFeatures() ? getLayoutId(str) : null;
    }

    public String convertBrIdToString(int i) {
        for (DataBinderMapper convertBrIdToString : this.mMappers) {
            String convertBrIdToString2 = convertBrIdToString.convertBrIdToString(i);
            if (convertBrIdToString2 != null) {
                return convertBrIdToString2;
            }
        }
        return loadFeatures() ? convertBrIdToString(i) : 0;
    }
}
