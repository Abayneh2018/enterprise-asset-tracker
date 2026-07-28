package com.assettracker.controller;

import com.assettracker.entity.Asset;
import com.assettracker.repository.AssetRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    @Autowired
    private AssetRepository assetRepository;

    // 1. GET ALL ASSETS: GET http://localhost:8080/api/assets
    @GetMapping
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    // 2. GET ASSET BY ID: GET http://localhost:8080/api/assets/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Asset> getAssetById(@PathVariable Long id) {
        return assetRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. CREATE NEW ASSET: POST http://localhost:8080/api/assets
    @PostMapping
    public ResponseEntity<Asset> createAsset(@Valid @RequestBody Asset asset) {
        Asset savedAsset = assetRepository.save(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAsset);
    }

    // 4. UPDATE EXISTING ASSET: PUT http://localhost:8080/api/assets/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Asset> updateAsset(@PathVariable Long id, @Valid @RequestBody Asset updatedAsset) {
        return assetRepository.findById(id)
                .map(existingAsset -> {
                    existingAsset.setName(updatedAsset.getName());
                    existingAsset.setCategory(updatedAsset.getCategory());
                    existingAsset.setStatus(updatedAsset.getStatus());
                    return ResponseEntity.ok(assetRepository.save(existingAsset));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE ASSET: DELETE http://localhost:8080/api/assets/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        if (assetRepository.existsById(id)) {
            assetRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}