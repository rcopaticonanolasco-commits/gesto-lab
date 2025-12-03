package com.gestorlab.event;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class EventBus {
    private final Map<Class<?>, List<EventListener<?>>> listeners = new ConcurrentHashMap<>();

    public <T> void register(Class<T> type, EventListener<T> l){
        listeners.computeIfAbsent(type, k -> new ArrayList<>()).add(l);
    }

    public <T> void publish(T event){
        List<EventListener<?>> ls = listeners.getOrDefault(event.getClass(), Collections.emptyList());
        for (EventListener<?> L : ls) {
            @SuppressWarnings("unchecked")
            EventListener<T> el = (EventListener<T>) L;
            el.onEvent(event);
        }
    }

    public interface EventListener<T>{ void onEvent(T e); }
}
