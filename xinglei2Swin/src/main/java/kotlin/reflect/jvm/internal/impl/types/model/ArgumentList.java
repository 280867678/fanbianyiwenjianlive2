package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;

public final class ArgumentList extends ArrayList<TypeArgumentMarker> implements TypeArgumentListMarker {
    public ArgumentList(int i) {
        super(i);
    }

    public final /* bridge */ boolean contains(Object obj) {
        return obj instanceof TypeArgumentMarker ? contains((TypeArgumentMarker) obj) : null;
    }

    public /* bridge */ boolean contains(TypeArgumentMarker typeArgumentMarker) {
        return super.contains(typeArgumentMarker);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final /* bridge */ int indexOf(Object obj) {
        return obj instanceof TypeArgumentMarker ? indexOf((TypeArgumentMarker) obj) : -1;
    }

    public /* bridge */ int indexOf(TypeArgumentMarker typeArgumentMarker) {
        return super.indexOf(typeArgumentMarker);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        return obj instanceof TypeArgumentMarker ? lastIndexOf((TypeArgumentMarker) obj) : -1;
    }

    public /* bridge */ int lastIndexOf(TypeArgumentMarker typeArgumentMarker) {
        return super.lastIndexOf(typeArgumentMarker);
    }

    public final /* bridge */ boolean remove(Object obj) {
        return obj instanceof TypeArgumentMarker ? remove((TypeArgumentMarker) obj) : null;
    }

    public /* bridge */ boolean remove(TypeArgumentMarker typeArgumentMarker) {
        return super.remove(typeArgumentMarker);
    }

    public final /* bridge */ int size() {
        return getSize();
    }
}
