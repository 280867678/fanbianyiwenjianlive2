package com.google.android.exoplayer2.extractor.mp4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class Atom$ContainerAtom extends Atom {
    public final List<Atom$ContainerAtom> containerChildren = new ArrayList();
    public final long endPosition;
    public final List<Atom$LeafAtom> leafChildren = new ArrayList();

    public Atom$ContainerAtom(int i, long j) {
        super(i);
        this.endPosition = j;
    }

    public void add(Atom$LeafAtom atom$LeafAtom) {
        this.leafChildren.add(atom$LeafAtom);
    }

    public void add(Atom$ContainerAtom atom$ContainerAtom) {
        this.containerChildren.add(atom$ContainerAtom);
    }

    public Atom$LeafAtom getLeafAtomOfType(int i) {
        int size = this.leafChildren.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom$LeafAtom atom$LeafAtom = (Atom$LeafAtom) this.leafChildren.get(i2);
            if (atom$LeafAtom.type == i) {
                return atom$LeafAtom;
            }
        }
        return 0;
    }

    public Atom$ContainerAtom getContainerAtomOfType(int i) {
        int size = this.containerChildren.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom$ContainerAtom atom$ContainerAtom = (Atom$ContainerAtom) this.containerChildren.get(i2);
            if (atom$ContainerAtom.type == i) {
                return atom$ContainerAtom;
            }
        }
        return 0;
    }

    public int getChildAtomOfTypeCount(int i) {
        int size = this.leafChildren.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((Atom$LeafAtom) this.leafChildren.get(i3)).type == i) {
                i2++;
            }
        }
        size = this.containerChildren.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((Atom$ContainerAtom) this.containerChildren.get(i4)).type == i) {
                i2++;
            }
        }
        return i2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Atom.getAtomTypeString(this.type));
        stringBuilder.append(" leaves: ");
        stringBuilder.append(Arrays.toString(this.leafChildren.toArray()));
        stringBuilder.append(" containers: ");
        stringBuilder.append(Arrays.toString(this.containerChildren.toArray()));
        return stringBuilder.toString();
    }
}
