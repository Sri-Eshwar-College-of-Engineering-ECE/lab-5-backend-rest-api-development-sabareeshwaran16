package com.example.api.service;

import com.example.api.dto.ResourceRequest;
import com.example.api.entity.Resource;
import com.example.api.entity.User;
import com.example.api.exception.ResourceNotFoundException;
import com.example.api.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final UserService userService;

    public List<Resource> getAll() {
        return resourceRepository.findAll();
    }

    public Resource getById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found with id: " + id));
    }

    public List<Resource> getByOwner(Long ownerId) {
        userService.getById(ownerId); // validates owner exists
        return resourceRepository.findByOwnerId(ownerId);
    }

    public Resource create(ResourceRequest request) {
        User owner = userService.getById(request.getOwnerId());
        Resource resource = new Resource();
        resource.setTitle(request.getTitle());
        resource.setDescription(request.getDescription());
        resource.setOwner(owner);
        return resourceRepository.save(resource);
    }

    public Resource update(Long id, ResourceRequest request) {
        Resource resource = getById(id);
        User owner = userService.getById(request.getOwnerId());
        resource.setTitle(request.getTitle());
        resource.setDescription(request.getDescription());
        resource.setOwner(owner);
        return resourceRepository.save(resource);
    }

    public void delete(Long id) {
        if (!resourceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found with id: " + id);
        }
        resourceRepository.deleteById(id);
    }
}
