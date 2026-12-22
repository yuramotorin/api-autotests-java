package io.github.yuramotorin.models;

import java.util.List;
import java.util.Objects;

public class Pet {
    private String name;
    private Long id;
    private PetStatus status;
    private List<Tag> tags;
    private Category category;
    private List<String> photoUrls;

    public Pet() {
    }

    public Pet(String name, Long id, PetStatus status, List<Tag> tags, Category category, List<String> photoUrls) {
        this.name = name;
        this.id = id;
        this.status = status;
        this.tags = tags;
        this.category = category;
        this.photoUrls = photoUrls;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStatus(PetStatus status) {
        this.status = status;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public PetStatus getStatus() {
        return status;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public Category getCategory() {
        return category;
    }

    public List<String> getPhotoUrls() {
        return photoUrls;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pet pet = (Pet) o;
        return Objects.equals(name, pet.name) && Objects.equals(id, pet.id) && status == pet.status && Objects.equals(tags, pet.tags) && Objects.equals(category, pet.category) && Objects.equals(photoUrls, pet.photoUrls);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, status, tags, category, photoUrls);
    }


    @Override
    public String toString() {
        return "Pet{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", status=" + status +
                ", tags=" + tags +
                ", category=" + category +
                ", photoUrls=" + photoUrls +
                '}';
    }
}
