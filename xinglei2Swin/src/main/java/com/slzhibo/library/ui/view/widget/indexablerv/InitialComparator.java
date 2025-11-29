package com.slzhibo.library.ui.view.widget.indexablerv;

import java.util.Comparator;

class InitialComparator<T extends IndexableEntity> implements Comparator<EntityWrapper<T>> {
    InitialComparator() {
    }

    public int compare(EntityWrapper<T> entityWrapper, EntityWrapper<T> entityWrapper2) {
        return entityWrapper.getIndex().compareTo(entityWrapper2.getIndex());
    }
}
