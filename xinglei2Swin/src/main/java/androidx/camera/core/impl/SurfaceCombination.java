package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

public final class SurfaceCombination {
    private final List<SurfaceConfig> mSurfaceConfigList = new ArrayList();

    private static void generateArrangements(List<int[]> list, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            Object obj;
            for (int i4 = 0; i4 < i2; i4++) {
                if (i3 == iArr[i4]) {
                    obj = 1;
                    break;
                }
            }
            obj = null;
            if (obj == null) {
                iArr[i2] = i3;
                generateArrangements(list, i, iArr, i2 + 1);
            }
        }
    }

    public boolean addSurfaceConfig(@NonNull SurfaceConfig surfaceConfig) {
        return this.mSurfaceConfigList.add(surfaceConfig);
    }

    public boolean removeSurfaceConfig(@NonNull SurfaceConfig surfaceConfig) {
        return this.mSurfaceConfigList.remove(surfaceConfig);
    }

    @NonNull
    public List<SurfaceConfig> getSurfaceConfigList() {
        return this.mSurfaceConfigList;
    }

    public boolean isSupported(@NonNull List<SurfaceConfig> list) {
        boolean z = true;
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.mSurfaceConfigList.size()) {
            return false;
        }
        for (int[] iArr : getElementsArrangements(this.mSurfaceConfigList.size())) {
            int i = 1;
            for (int i2 = 0; i2 < this.mSurfaceConfigList.size(); i2++) {
                if (iArr[i2] < list.size()) {
                    i &= ((SurfaceConfig) this.mSurfaceConfigList.get(i2)).isSupported((SurfaceConfig) list.get(iArr[i2]));
                    if (i == 0) {
                        continue;
                        break;
                    }
                }
            }
            if (i != 0) {
                break;
            }
        }
        z = false;
        return z;
    }

    private List<int[]> getElementsArrangements(int i) {
        List<int[]> arrayList = new ArrayList();
        generateArrangements(arrayList, i, new int[i], 0);
        return arrayList;
    }
}
